package com.erp.student.repository;

import com.erp.student.model.Resumes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepository extends JpaRepository<Resumes, Long> {
}
