package com.erp.student.controller;

import com.erp.student.model.Users;
import com.erp.student.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username, @RequestParam String password, HttpSession session) {
        Users user = authService.login(username, password);
        if (user == null) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        if (!Boolean.TRUE.equals(user.getIsActive())) {
            return ResponseEntity.status(403).body("User inactive");
        }
        session.setAttribute("userId", user.getUserId());
        session.setAttribute("role", user.getRole().name());
        return ResponseEntity.ok(user);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok("Logged out");
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(HttpSession session) {
        Long uid = (Long) session.getAttribute("userId");
        if (uid == null) return ResponseEntity.status(401).body("Not logged in");
        Users u = authService.findById(uid);
        return ResponseEntity.ok(u);
    }
}
