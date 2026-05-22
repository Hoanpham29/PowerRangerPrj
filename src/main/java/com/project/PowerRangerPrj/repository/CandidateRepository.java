package com.project.PowerRangerPrj.repository;

import com.project.PowerRangerPrj.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    List<Candidate> findByType(Candidate.CandidateType type);
    boolean existsByEmail(String email);
    Optional<Candidate> findByEmail(String email);

}