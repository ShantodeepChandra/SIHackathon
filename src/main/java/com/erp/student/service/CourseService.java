package com.erp.student.service;

import com.erp.student.model.Courses;
import com.erp.student.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repo;

    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    public List<Courses> getAll() {
        return repo.findAll();
    }

    public Courses getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Courses create(Courses c) {
        return repo.save(c);
    }

    public Courses update(Long id, Courses c) {
        Courses existing = repo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setCourseCode(c.getCourseCode());
        existing.setCourseName(c.getCourseName());
        existing.setDepartmentId(c.getDepartmentId());
        existing.setSemester(c.getSemester());
        existing.setFacultyId(c.getFacultyId());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
