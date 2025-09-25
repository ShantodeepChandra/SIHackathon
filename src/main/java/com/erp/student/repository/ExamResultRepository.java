package com.erp.student.repository;

import com.erp.student.model.ExamResults;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExamResultRepository extends JpaRepository<ExamResults, Long> {

    // Custom finder methods if needed
    List<ExamResults> findBySubmissionId(Long submissionId);

    List<ExamResults> findByEvaluatedBy(Long evaluatorId);

    List<ExamResults> findByMarksObtainedGreaterThanEqual(Integer marks);
}