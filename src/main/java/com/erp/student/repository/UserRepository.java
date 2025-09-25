package com.erp.student.repository;

import com.erp.student.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByUsername(String username);
    Optional<Users> findByEmail(String email);

    // 👇 Add this method
    Optional<Users> findByUsernameAndPassword(String username, String password);
}
