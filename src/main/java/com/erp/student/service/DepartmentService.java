package com.erp.student.service;

import com.erp.student.model.Departments;
import com.erp.student.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository repo;
    public DepartmentService(DepartmentRepository repo) { this.repo = repo; }

    public List<Departments> getAll() { return repo.findAll(); }
    public Departments getById(Long id) { return repo.findById(id).orElse(null); }
    public Departments save(Departments d) { return repo.save(d); }
}
