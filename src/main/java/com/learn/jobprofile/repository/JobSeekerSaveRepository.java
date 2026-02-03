package com.learn.jobprofile.repository;

import com.learn.jobprofile.entity.JobPostActivity;
import com.learn.jobprofile.entity.JobSeekerProfile;
import com.learn.jobprofile.entity.JobSeekerSave;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface JobSeekerSaveRepository extends JpaRepository<JobSeekerSave,Integer> {

    public List<JobSeekerSave> findByUserId(JobSeekerProfile userAccountId);
    List<JobSeekerSave> findByJob(JobPostActivity job);
}
