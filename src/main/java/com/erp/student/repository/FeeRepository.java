package com.erp.student.repository;

import com.erp.student.model.Fees;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeeRepository extends JpaRepository<Fees, Long> {
}
