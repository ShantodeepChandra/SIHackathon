package com.erp.student.controller;

import com.erp.student.model.ExamResults;
import com.erp.student.service.ResultService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
public class ResultController {

    private final ResultService service;

    public ResultController(ResultService service) {
        this.service = service;
    }

    @GetMapping
    public List<ExamResults> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExamResults> getById(@PathVariable Long id) {
        ExamResults result = service.getById(id);
        return (result != null) ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ExamResults create(@RequestBody ExamResults result) {
        return service.create(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExamResults> update(@PathVariable Long id, @RequestBody ExamResults result) {
        ExamResults updated = service.update(id, result);
        return (updated != null) ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
}
