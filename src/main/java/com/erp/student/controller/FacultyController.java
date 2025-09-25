package com.erp.student.controller;

import com.erp.student.model.Faculty;
import com.erp.student.service.FacultyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faculty")
public class FacultyController {
    private final FacultyService facultyService;
    public FacultyController(FacultyService facultyService) { this.facultyService = facultyService; }

    @GetMapping
    public List<Faculty> all() { return facultyService.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Faculty f = facultyService.getById(id);
        if (f == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(f);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Faculty f) {
        Faculty saved = facultyService.save(f);
        return ResponseEntity.ok(saved);
    }
}
