package com.cjbarr.jobtracker.service;

import com.cjbarr.jobtracker.entity.JobApplication;

import java.util.List;

public interface JobApplicationService {

    List<JobApplication> findAll(String username);

    JobApplication findById(int id, String username);

    JobApplication save(JobApplication jobApplication, String username);

    void deleteById(int id, String username);
}
