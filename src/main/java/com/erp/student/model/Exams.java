package com.erp.student.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="exams")
public class Exams {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long examId;

    private Long courseId;
    private String examType;
    private LocalDate date;

    private java.time.LocalDateTime createdAt = java.time.LocalDateTime.now();

	public Long getExamId() {
		return examId;
	}

	public void setExamId(Long examId) {
		this.examId = examId;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public String getExamType() {
		return examType;
	}

	public void setExamType(String examType) {
		this.examType = examType;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public java.time.LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(java.time.LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

   
}
