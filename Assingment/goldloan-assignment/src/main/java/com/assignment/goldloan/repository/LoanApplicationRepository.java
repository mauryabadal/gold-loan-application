package com.assignment.goldloan.repository;

import com.assignment.goldloan.model.LoanApplication;
import com.assignment.goldloan.model.LoanStage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
    List<LoanApplication> findByStage(LoanStage stage);
    List<LoanApplication> findByBranch(String branch);

    @Query("SELECT COUNT(l) FROM LoanApplication l WHERE l.stage = :stage")
    long countByStage(@Param("stage") LoanStage stage);
}
