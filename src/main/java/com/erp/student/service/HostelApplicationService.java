package com.erp.student.service;

import com.erp.student.model.HostelApplications;
import com.erp.student.repository.HostelApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HostelApplicationService {

    private final HostelApplicationRepository repository;

    public HostelApplicationService(HostelApplicationRepository repository) {
        this.repository = repository;
    }

    public HostelApplications createApplication(HostelApplications app) {
        return repository.save(app);
    }

    public List<HostelApplications> getAllApplications() {
        return repository.findAll();
    }

    public Optional<HostelApplications> getApplicationById(Long id) {
        return repository.findById(id);
    }
}
