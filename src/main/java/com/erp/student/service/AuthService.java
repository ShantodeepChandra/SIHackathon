package com.erp.student.service;

import com.erp.student.model.Users;
import com.erp.student.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Users login(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password)
                .orElse(null); // return null if not found
    }

    public Users findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
}
