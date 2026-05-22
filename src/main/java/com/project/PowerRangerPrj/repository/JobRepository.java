package com.project.PowerRangerPrj.repository;

import com.project.PowerRangerPrj.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByEmployerId(Long employerId);
    List<Job> findByJobType(String jobType);
    List<Job> findByTitleContainingIgnoreCase(String keyword);
}