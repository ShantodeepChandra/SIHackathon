package com.erp.student.controller;

import com.erp.student.model.Courses;
import com.erp.student.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping
    public List<Courses> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Courses> getById(@PathVariable Long id) {
        Courses c = service.getById(id);
        return (c != null) ? ResponseEntity.ok(c) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Courses create(@RequestBody Courses course) {
        return service.create(course);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Courses> update(@PathVariable Long id, @RequestBody Courses course) {
        Courses updated = service.update(id, course);
        return (updated != null) ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
