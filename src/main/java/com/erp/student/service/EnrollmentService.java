package com.erp.student.service;

import com.erp.student.model.Enrollments;
import com.erp.student.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository repo;

    public EnrollmentService(EnrollmentRepository repo) {
        this.repo = repo;
    }

    public List<Enrollments> getAll() {
        return repo.findAll();
    }

    public Enrollments getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Enrollments create(Enrollments e) {
        return repo.save(e);
    }

    public Enrollments update(Long id, Enrollments e) {
        Enrollments existing = repo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setCourseId(e.getCourseId());
        existing.setStudentId(e.getStudentId());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
