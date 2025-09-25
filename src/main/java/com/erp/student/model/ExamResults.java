package com.erp.student.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="exam_results")
public class ExamResults {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long resultId;

    private Long submissionId;
    private Integer marksObtained;
    private Long evaluatedBy;
    private Double plagiarismScore;

    private LocalDateTime createdAt = LocalDateTime.now();

	public Long getResultId() {
		return resultId;
	}

	public void setResultId(Long resultId) {
		this.resultId = resultId;
	}

	public Long getSubmissionId() {
		return submissionId;
	}

	public void setSubmissionId(Long submissionId) {
		this.submissionId = submissionId;
	}

	public Integer getMarksObtained() {
		return marksObtained;
	}

	public void setMarksObtained(Integer marksObtained) {
		this.marksObtained = marksObtained;
	}

	public Long getEvaluatedBy() {
		return evaluatedBy;
	}

	public void setEvaluatedBy(Long evaluatedBy) {
		this.evaluatedBy = evaluatedBy;
	}

	public Double getPlagiarismScore() {
		return plagiarismScore;
	}

	public void setPlagiarismScore(Double plagiarismScore) {
		this.plagiarismScore = plagiarismScore;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

   
}
