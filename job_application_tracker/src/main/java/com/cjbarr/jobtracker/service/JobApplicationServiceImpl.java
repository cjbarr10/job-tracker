package com.cjbarr.jobtracker.service;

import com.cjbarr.jobtracker.dao.JobApplicationRepository;
import com.cjbarr.jobtracker.entity.JobApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository repository;

    @Autowired
    public JobApplicationServiceImpl(JobApplicationRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<JobApplication> findAll(String username) {
        return repository.findByUsername(username);
    }

    @Override
    public JobApplication findById(int id, String username) {
        Optional<JobApplication> result = repository.findById(id);

        // Someone else's application looks the same as a missing one.
        if (result.isPresent() && result.get().getUsername().equals(username)) {
            return result.get();
        }
        else {
            throw new JobApplicationNotFoundException("Job application id not found - " + id);
        }
    }

    @Override
    public JobApplication save(JobApplication jobApplication, String username) {
        // id 0 means new. Anything else is an update, so check that this user owns it.
        if (jobApplication.getId() != 0) {
            findById(jobApplication.getId(), username);
        }
        jobApplication.setUsername(username);
        return repository.save(jobApplication);
    }

    @Override
    public void deleteById(int id, String username) {
        // Throws an exception if this user does not own it.
        findById(id, username);

        repository.deleteById(id);
    }
}
