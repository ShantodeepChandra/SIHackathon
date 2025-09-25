package com.erp.student.service;

import com.erp.student.model.Students;
import com.erp.student.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Students> getAll() { return repo.findAll(); }

    public Students getById(Long id) { return repo.findById(id).orElse(null); }

    public Students findByRoll(String roll) { return repo.findByRollNo(roll); }

    public Students create(Students s) { return repo.save(s); }

    public Students update(Students s) { return repo.save(s); }

    public void delete(Long id) { repo.deleteById(id); }
}
