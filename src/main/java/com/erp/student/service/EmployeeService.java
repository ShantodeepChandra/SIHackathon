package com.erp.student.service;

import com.erp.student.model.Employees;
import com.erp.student.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo) { this.repo = repo; }

    public List<Employees> getAll() { return repo.findAll(); }
    public Employees getById(Long id) { return repo.findById(id).orElse(null); }
    public Employees save(Employees e) { return repo.save(e); }
}
