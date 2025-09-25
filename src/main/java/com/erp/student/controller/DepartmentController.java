package com.erp.student.controller;

import com.erp.student.model.Departments;
import com.erp.student.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService departmentService;
    public DepartmentController(DepartmentService departmentService) { this.departmentService = departmentService; }

    @GetMapping
    public List<Departments> all() { return departmentService.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Departments d = departmentService.getById(id);
        if (d == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(d);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Departments d) {
        Departments saved = departmentService.save(d);
        return ResponseEntity.ok(saved);
    }
}
