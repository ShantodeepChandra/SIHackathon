package com.erp.student.service;

import com.erp.student.model.ExamResults;
import com.erp.student.repository.ExamResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultService {

    private final ExamResultRepository repo;

    public ResultService(ExamResultRepository repo) {
        this.repo = repo;
    }

    public List<ExamResults> getAll() {
        return repo.findAll();
    }

    public ExamResults getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public ExamResults create(ExamResults r) {
        return repo.save(r);
    }

    public ExamResults update(Long id, ExamResults r) {
        ExamResults existing = repo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setMarksObtained(r.getMarksObtained());
        existing.setEvaluatedBy(r.getEvaluatedBy());
        existing.setPlagiarismScore(r.getPlagiarismScore());
        return repo.save(existing);
    }
}
