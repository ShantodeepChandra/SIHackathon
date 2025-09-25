package com.erp.student.repository;

import com.erp.student.model.HostelApplications;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HostelApplicationRepository extends JpaRepository<HostelApplications, Long> {
}
