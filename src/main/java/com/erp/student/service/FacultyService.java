package com.erp.student.service;

import com.erp.student.model.Faculty;
import com.erp.student.repository.FacultyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacultyService {
    private final FacultyRepository repo;
    public FacultyService(FacultyRepository repo) { this.repo = repo; }

    public List<Faculty> getAll() { return repo.findAll(); }
    public Faculty getById(Long id) { return repo.findById(id).orElse(null); }
    public Faculty save(Faculty f) { return repo.save(f); }
}
