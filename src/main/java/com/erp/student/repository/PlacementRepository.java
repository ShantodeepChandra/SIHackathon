package com.erp.student.repository;

import com.erp.student.model.Placements;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlacementRepository extends JpaRepository<Placements, Long> {
}
