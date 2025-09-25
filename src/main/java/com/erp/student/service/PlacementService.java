package com.erp.student.service;

import com.erp.student.model.Placements;
import com.erp.student.model.PlacementApplications;
import com.erp.student.repository.PlacementRepository;
import com.erp.student.repository.PlacementApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlacementService {
    private final PlacementRepository placementRepo;
    private final PlacementApplicationRepository appRepo;

    public PlacementService(PlacementRepository placementRepo, PlacementApplicationRepository appRepo) {
        this.placementRepo = placementRepo;
        this.appRepo = appRepo;
    }

    // Placement officers
    public List<Placements> getAllOfficers() {
        return placementRepo.findAll();
    }

    public Placements createOfficer(Placements officer) {
        return placementRepo.save(officer);
    }

    // Applications
    public PlacementApplications apply(PlacementApplications application) {
        return appRepo.save(application);
    }

    public List<PlacementApplications> getApplicationsForOfficer(Long officerId) {
        return appRepo.findByOfficerId(officerId);
    }

    public List<PlacementApplications> getApplicationsForStudent(Long studentId) {
        return appRepo.findByStudentId(studentId);
    }
}
