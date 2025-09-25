package com.erp.student.model;

import jakarta.persistence.*;

@Entity
@Table(name="hostels")
public class Hostels {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long hostelId;

    private String name;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private Long wardenId;

    public enum Gender { M, F }

	public Long getHostelId() {
		return hostelId;
	}

	public void setHostelId(Long hostelId) {
		this.hostelId = hostelId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public Long getWardenId() {
		return wardenId;
	}

	public void setWardenId(Long wardenId) {
		this.wardenId = wardenId;
	}

    
}
