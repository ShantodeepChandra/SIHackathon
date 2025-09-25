package com.erp.student.controller;

import com.erp.student.model.Attendance;
import com.erp.student.service.AttendanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService svc;

    public AttendanceController(AttendanceService svc) {
        this.svc = svc;
    }

    @GetMapping
    public List<Attendance> all() { return svc.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Attendance a = svc.getById(id);
        return (a != null) ? ResponseEntity.ok(a) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Attendance create(@RequestBody Attendance a) { return svc.save(a); }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Attendance a) {
        a.setAttendanceId(id);
        return ResponseEntity.ok(svc.save(a));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        svc.delete(id);
        return ResponseEntity.ok().build();
    }
}
