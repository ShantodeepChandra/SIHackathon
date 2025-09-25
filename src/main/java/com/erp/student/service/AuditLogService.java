package com.erp.student.service;

import com.erp.student.model.AuditLogs;
import com.erp.student.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditLogService {
    private final AuditLogRepository repo;

    public AuditLogService(AuditLogRepository repo) {
        this.repo = repo;
    }

    public List<AuditLogs> getAll() { return repo.findAll(); }
    public AuditLogs save(AuditLogs log) { return repo.save(log); }
}
