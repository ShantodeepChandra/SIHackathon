package com.erp.student.controller;

import com.erp.student.model.HostelApplications;
import com.erp.student.repository.HostelApplicationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hostel/applications")
public class HostelApplicationController {

    private final HostelApplicationRepository repo;

    public HostelApplicationController(HostelApplicationRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public HostelApplications apply(@RequestBody HostelApplications app) {
        return repo.save(app);
    }

    @GetMapping
    public List<HostelApplications> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public HostelApplications getById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
}
