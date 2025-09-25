package com.erp.student.service;

import com.erp.student.model.Users;
import com.erp.student.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<Users> getAll() {
        return repo.findAll();
    }

    public Users getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Users create(Users u) {
        return repo.save(u);
    }

    public Users update(Long id, Users u) {
        Users existing = repo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setUsername(u.getUsername());
        existing.setPassword(u.getPassword());
        existing.setEmail(u.getEmail());
        existing.setRole(u.getRole());
        existing.setIsActive(u.getIsActive());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
