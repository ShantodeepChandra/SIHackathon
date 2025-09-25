package com.erp.student.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="grievances")
public class Grievances {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long grievanceId;

    private Long studentId;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Column(columnDefinition="TEXT")
    private String description;

    private Long fwdUserId;
    private String status;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    public enum Category { Academics, Placement, Administrative, Hostel, Fees }

	public Long getGrievanceId() {
		return grievanceId;
	}

	public void setGrievanceId(Long grievanceId) {
		this.grievanceId = grievanceId;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getFwdUserId() {
		return fwdUserId;
	}

	public void setFwdUserId(Long fwdUserId) {
		this.fwdUserId = fwdUserId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

   
}
