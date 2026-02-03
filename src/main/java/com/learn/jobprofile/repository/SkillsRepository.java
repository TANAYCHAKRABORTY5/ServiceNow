package com.learn.jobprofile.repository;

import com.learn.jobprofile.entity.Skills;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillsRepository extends JpaRepository<Skills, Integer> {
}