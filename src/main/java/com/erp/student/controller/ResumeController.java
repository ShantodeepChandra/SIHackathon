package com.erp.student.controller;

import com.erp.student.model.ResumeUploads;
import com.erp.student.model.Resumes;
import com.erp.student.service.ResumeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    /**
     * Upload student’s resume file
     * Tested in Postman:
     *   POST http://localhost:8080/api/resumes/upload
     *   Body -> form-data
     *     KEY: studentId (Text)
     *     KEY: file      (File)
     */
    @PostMapping(value = "/upload", consumes = {"multipart/form-data"})
    public ResponseEntity<?> uploadResume(
            @RequestParam("studentId") Long studentId,
            @RequestPart("file") MultipartFile file) {
        try {
            ResumeUploads saved = resumeService.uploadResume(studentId, file);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error uploading resume: " + e.getMessage());
        }
    }

    /**
     * Save system-generated resume (from Resume Builder)
     * Tested in Postman:
     *   POST http://localhost:8080/api/resumes/generate
     *   Body -> form-data
     *     KEY: studentId (Text)
     *     KEY: filePath  (Text)
     */
    @PostMapping("/generate")
    public ResponseEntity<?> saveGeneratedResume(
            @RequestParam("studentId") Long studentId,
            @RequestParam("filePath") String filePath) {
        try {
            Resumes saved = resumeService.saveGeneratedResume(studentId, filePath);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error generating resume: " + e.getMessage());
        }
    }
}
