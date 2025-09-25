package com.erp.student.controller;

import com.erp.student.model.AuditLogs;
import com.erp.student.service.AuditLogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class AuditLogController {

    private final AuditLogService svc;

    public AuditLogController(AuditLogService svc) {
        this.svc = svc;
    }

    @GetMapping
    public List<AuditLogs> all() { return svc.getAll(); }

    @PostMapping
    public AuditLogs create(@RequestBody AuditLogs log) { return svc.save(log); }
}
