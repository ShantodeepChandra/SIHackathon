package com.erp.student.repository;

import com.erp.student.model.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Students, Long> {
    Students findByRollNo(String rollNo);
    Optional<Students> findByUserId(Long userId);
}
