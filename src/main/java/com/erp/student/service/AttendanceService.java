package com.erp.student.service;

import com.erp.student.model.Attendance;
import com.erp.student.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {
    private final AttendanceRepository repo;

    public AttendanceService(AttendanceRepository repo) {
        this.repo = repo;
    }

    public List<Attendance> getAll() { return repo.findAll(); }
    public Attendance getById(Long id) { return repo.findById(id).orElse(null); }
    public Attendance save(Attendance a) { return repo.save(a); }
    public void delete(Long id) { repo.deleteById(id); }
}
