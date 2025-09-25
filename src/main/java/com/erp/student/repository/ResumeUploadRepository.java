package com.erp.student.repository;

import com.erp.student.model.ResumeUploads;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeUploadRepository extends JpaRepository<ResumeUploads, Long> {
}
