package com.erp.student.service;

import com.erp.student.model.ResumeUploads;
import com.erp.student.model.Resumes;
import com.erp.student.repository.ResumeUploadRepository;
import com.erp.student.repository.ResumeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

@Service
public class ResumeService {
    private final ResumeUploadRepository uploadRepo;
    private final ResumeRepository resumeRepo;

    public ResumeService(ResumeUploadRepository uploadRepo, ResumeRepository resumeRepo) {
        this.uploadRepo = uploadRepo;
        this.resumeRepo = resumeRepo;
    }

    public ResumeUploads uploadResume(Long studentId, MultipartFile file) throws IOException {
        String uploadDir = "uploads/resumes/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        String filePath = uploadDir + System.currentTimeMillis() + "_" + file.getOriginalFilename();
        file.transferTo(new File(filePath));

        ResumeUploads upload = new ResumeUploads();
        upload.setStudentId(studentId);
        upload.setFilePath(filePath);

        return uploadRepo.save(upload);
    }

    public Resumes saveGeneratedResume(Long studentId, String filePath) {
        Resumes resume = new Resumes();
        resume.setStudentId(studentId);
        resume.setGeneratedFile(filePath);
        return resumeRepo.save(resume);
    }

    public Optional<ResumeUploads> getUpload(Long id) {
        return uploadRepo.findById(id);
    }

    public Optional<Resumes> getGeneratedResume(Long id) {
        return resumeRepo.findById(id);
    }
}
