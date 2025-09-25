package com.erp.student.repository;
import com.erp.student.model.Hostels;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HostelRepository extends JpaRepository<Hostels, Long> {
}
