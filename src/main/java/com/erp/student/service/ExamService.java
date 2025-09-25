package com.erp.student.service;

import com.erp.student.model.Exams;
import com.erp.student.repository.ExamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamService {
    private final ExamRepository repo;

    public ExamService(ExamRepository repo) {
        this.repo = repo;
    }

    public List<Exams> getAll() { return repo.findAll(); }
    public Exams getById(Long id) { return repo.findById(id).orElse(null); }
    public Exams save(Exams e) { return repo.save(e); }
    public void delete(Long id) { repo.deleteById(id); }
}
