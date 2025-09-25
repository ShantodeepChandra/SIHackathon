package com.erp.student.controller;

import com.erp.student.model.Enrollments;
import com.erp.student.service.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Enrollments> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enrollments> getById(@PathVariable Long id) {
        Enrollments e = service.getById(id);
        return (e != null) ? ResponseEntity.ok(e) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Enrollments create(@RequestBody Enrollments enrollment) {
        return service.create(enrollment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enrollments> update(@PathVariable Long id, @RequestBody Enrollments enrollment) {
        Enrollments updated = service.update(id, enrollment);
        return (updated != null) ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
