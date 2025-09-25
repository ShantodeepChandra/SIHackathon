package com.erp.student.controller;

import com.erp.student.model.Hostels;
import com.erp.student.service.HostelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hostels")
public class HostelController {

    private final HostelService svc;

    public HostelController(HostelService svc) {
        this.svc = svc;
    }

    @GetMapping
    public List<Hostels> all() { return svc.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Hostels h = svc.getById(id);
        return (h != null) ? ResponseEntity.ok(h) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Hostels create(@RequestBody Hostels h) { return svc.save(h); }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Hostels h) {
        h.setHostelId(id);
        return ResponseEntity.ok(svc.save(h));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        svc.delete(id);
        return ResponseEntity.ok().build();
    }
}
