package com.erp.student.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="attendance")
public class Attendance {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long attendanceId;

    private Long courseId;
    private Long studentId;

    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Long markedBy;

    public enum Status { Present, Absent, Leave }

	public Long getAttendanceId() {
		return attendanceId;
	}

	public void setAttendanceId(Long attendanceId) {
		this.attendanceId = attendanceId;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public Long getMarkedBy() {
		return markedBy;
	}

	public void setMarkedBy(Long markedBy) {
		this.markedBy = markedBy;
	}

}
