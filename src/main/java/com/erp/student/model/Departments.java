package com.erp.student.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="departments")
public class Departments {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long departmentId;

    private String name;
    private Long hodId;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
	public Long getDepartmentId() {
		return departmentId;
	}
	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Long getHodId() {
		return hodId;
	}
	public void setHodId(Long hodId) {
		this.hodId = hodId;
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
