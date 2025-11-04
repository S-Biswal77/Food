package com.foodretail.foodretail_backend.service;

import com.foodretail.foodretail_backend.model.Admin;
import com.foodretail.foodretail_backend.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository adminRepository;

    public Admin registerAdmin(Admin admin) {
        if (adminRepository.findByEmail(admin.getEmail()).isPresent()) {
            throw new RuntimeException("Admin already exists with email " + admin.getEmail());
        }
        admin.setRole("ADMIN");
        return adminRepository.save(admin);
    }

    public Admin loginAdmin(String email, String password) {
        return adminRepository.findByEmail(email)
                .filter(a -> a.getPassword().equals(password))
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
    }
}