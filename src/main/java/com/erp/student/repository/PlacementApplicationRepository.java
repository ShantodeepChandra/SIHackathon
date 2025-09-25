package com.erp.student.repository;

import com.erp.student.model.PlacementApplications;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlacementApplicationRepository extends JpaRepository<PlacementApplications, Long> {
    List<PlacementApplications> findByOfficerId(Long officerId);
    List<PlacementApplications> findByStudentId(Long studentId);
}
