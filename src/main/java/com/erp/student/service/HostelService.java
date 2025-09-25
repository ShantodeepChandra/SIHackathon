package com.erp.student.service;

import com.erp.student.model.Hostels;
import com.erp.student.repository.HostelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HostelService {
    private final HostelRepository repo;

    public HostelService(HostelRepository repo) {
        this.repo = repo;
    }

    public List<Hostels> getAll() { return repo.findAll(); }
    public Hostels getById(Long id) { return repo.findById(id).orElse(null); }
    public Hostels save(Hostels h) { return repo.save(h); }
    public void delete(Long id) { repo.deleteById(id); }
}
