package com.erp.student.controller;

import com.erp.student.model.Placements;
import com.erp.student.model.PlacementApplications;
import com.erp.student.service.PlacementService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/placements")
public class PlacementController {

    private final PlacementService placementService;

    public PlacementController(PlacementService placementService) {
        this.placementService = placementService;
    }

    // CRUD for Placement Officers
    @GetMapping("/officers")
    public List<Placements> getAllOfficers() {
        return placementService.getAllOfficers();
    }

    @PostMapping("/officers")
    public Placements createOfficer(@RequestBody Placements officer) {
        return placementService.createOfficer(officer);
    }

    // Student applies to officer
    @PostMapping("/applications")
    public PlacementApplications apply(@RequestBody PlacementApplications application) {
        return placementService.apply(application);
    }

    @GetMapping("/applications/officer/{officerId}")
    public List<PlacementApplications> getApplicationsForOfficer(@PathVariable Long officerId) {
        return placementService.getApplicationsForOfficer(officerId);
    }

    @GetMapping("/applications/student/{studentId}")
    public List<PlacementApplications> getApplicationsForStudent(@PathVariable Long studentId) {
        return placementService.getApplicationsForStudent(studentId);
    }
}
