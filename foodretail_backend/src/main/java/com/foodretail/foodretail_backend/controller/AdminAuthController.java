package com.foodretail.foodretail_backend.controller;

import com.foodretail.foodretail_backend.model.Admin;
import com.foodretail.foodretail_backend.service.AdminService;
import lombok.RequiredArgsConstructor;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/auth")
@RequiredArgsConstructor
//@CrossOrigin(origins = {"http://127.0.0.1:5501", "http://localhost:5501"})
//CORS ISSUE
public class AdminAuthController {

    private final AdminService adminService;

    // ✅ Admin Registration
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Admin admin) {
        try {
            Admin savedAdmin = adminService.registerAdmin(admin);
            return ResponseEntity.ok(savedAdmin);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // ✅ Admin Login
    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody Admin admin) {
    try {
        Admin loggedIn = adminService.loginAdmin(admin.getEmail(), admin.getPassword());
        if (loggedIn != null) {
            Map<String, Object> resp = Map.of(
                "success", true,
                "token", "your-jwt-token",
                "admin", loggedIn
            );
            return ResponseEntity.ok(resp);
        } else {
            Map<String, Object> resp = Map.of(
                "success", false,
                "error", "Invalid email or password"
            );
            return ResponseEntity.status(401).body(resp); // ⚠ HTTP 401 for failed login
        }
    } catch (Exception e) {
        Map<String, Object> resp = Map.of(
            "success", false,
            "error", "Server error: " + e.getMessage()
        );
        return ResponseEntity.status(500).body(resp);
    }
}


}
