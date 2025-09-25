package com.erp.student.controller;

import com.erp.student.model.Exams;
import com.erp.student.service.ExamService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
public class ExamController {

    private final ExamService svc;

    public ExamController(ExamService svc) {
        this.svc = svc;
    }

    @GetMapping
    public List<Exams> all() { return svc.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Exams e = svc.getById(id);
        return (e != null) ? ResponseEntity.ok(e) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Exams create(@RequestBody Exams e) { return svc.save(e); }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Exams e) {
        e.setExamId(id);
        return ResponseEntity.ok(svc.save(e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        svc.delete(id);
        return ResponseEntity.ok().build();
    }
}
