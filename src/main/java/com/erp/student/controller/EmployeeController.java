package com.erp.student.controller;

import com.erp.student.model.Employees;
import com.erp.student.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) { this.employeeService = employeeService; }

    @GetMapping
    public List<Employees> all() { return employeeService.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Employees e = employeeService.getById(id);
        if (e == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(e);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Employees e) {
        Employees saved = employeeService.save(e);
        return ResponseEntity.ok(saved);
    }
}
