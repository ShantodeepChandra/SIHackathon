package com.erp.student.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="contest_attempts")
public class ContestAttempts {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long attemptId;

    private Long contestId;
    private Long studentId;
    private Double scorePercent;
    private Integer pointsAwarded;

    @Column(columnDefinition="JSON")
    private String proctoringFlags;

    private LocalDateTime submittedAt = LocalDateTime.now();

	public Long getAttemptId() {
		return attemptId;
	}

	public void setAttemptId(Long attemptId) {
		this.attemptId = attemptId;
	}

	public Long getContestId() {
		return contestId;
	}

	public void setContestId(Long contestId) {
		this.contestId = contestId;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public Double getScorePercent() {
		return scorePercent;
	}

	public void setScorePercent(Double scorePercent) {
		this.scorePercent = scorePercent;
	}

	public Integer getPointsAwarded() {
		return pointsAwarded;
	}

	public void setPointsAwarded(Integer pointsAwarded) {
		this.pointsAwarded = pointsAwarded;
	}

	public String getProctoringFlags() {
		return proctoringFlags;
	}

	public void setProctoringFlags(String proctoringFlags) {
		this.proctoringFlags = proctoringFlags;
	}

	public LocalDateTime getSubmittedAt() {
		return submittedAt;
	}

	public void setSubmittedAt(LocalDateTime submittedAt) {
		this.submittedAt = submittedAt;
	}

  
}
