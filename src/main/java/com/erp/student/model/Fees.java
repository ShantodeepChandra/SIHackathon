package com.erp.student.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="fees")
public class Fees {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long feeId;

    private Long studentId;
    private Double totalAmount;
    private Double discountApplied = 0.0;
    private Double netPayable;
    private String status; // Pending, Paid, Partial

    private LocalDateTime createdAt = LocalDateTime.now();

	public Long getFeeId() {
		return feeId;
	}

	public void setFeeId(Long feeId) {
		this.feeId = feeId;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Double getDiscountApplied() {
		return discountApplied;
	}

	public void setDiscountApplied(Double discountApplied) {
		this.discountApplied = discountApplied;
	}

	public Double getNetPayable() {
		return netPayable;
	}

	public void setNetPayable(Double netPayable) {
		this.netPayable = netPayable;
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

   
}
