package com.learn.jobprofile.repository;

import com.learn.jobprofile.entity.JobPostActivity;
import com.learn.jobprofile.entity.JobSeekerApply;
import com.learn.jobprofile.entity.JobSeekerProfile;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobSeekerApplyRepository extends JpaRepository<JobSeekerApply, CriteriaBuilder.In> {

    List<JobSeekerApply> findByUserId(JobSeekerProfile userId);
    List<JobSeekerApply> findByJob(JobPostActivity job);
}
