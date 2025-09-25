package com.erp.student.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="contests")
public class Contests {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long contestId;

    private LocalDate date;
    private Integer durationMinutes;
    private String status; // Scheduled, Ongoing, Completed
	public Long getContestId() {
		return contestId;
	}
	public void setContestId(Long contestId) {
		this.contestId = contestId;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public Integer getDurationMinutes() {
		return durationMinutes;
	}
	public void setDurationMinutes(Integer durationMinutes) {
		this.durationMinutes = durationMinutes;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

    
}
