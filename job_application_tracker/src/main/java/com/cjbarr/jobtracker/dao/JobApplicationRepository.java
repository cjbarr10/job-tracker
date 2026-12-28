package com.cjbarr.jobtracker.dao;

import com.cjbarr.jobtracker.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Integer> {

    // One user's applications, newest first.
    @Query("SELECT a FROM JobApplication a WHERE a.username = :username ORDER BY a.dateApplied DESC")
    List<JobApplication> findByUsername(String username);
}
