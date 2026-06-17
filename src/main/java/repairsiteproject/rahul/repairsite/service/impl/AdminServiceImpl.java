package repairsiteproject.rahul.repairsite.service.impl;

import repairsiteproject.rahul.repairsite.dto.AdminDTO;
import repairsiteproject.rahul.repairsite.model.Admin;
import repairsiteproject.rahul.repairsite.repository.AdminRepository;
import repairsiteproject.rahul.repairsite.service.AdminService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminServiceImpl(AdminRepository adminRepository,
                            PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // REGISTER ADMIN
    @Override
    public Admin registerAdmin(AdminDTO dto) {

        Admin admin = new Admin();

        admin.setName(dto.getName());
        admin.setEmail(dto.getEmail());
        admin.setUsername(dto.getUsername());

        // Encrypt Password
        admin.setPassword(passwordEncoder.encode(dto.getPassword()));

        admin.setRole(dto.getRole());
        admin.setImageUrl(dto.getImageUrl());

        return adminRepository.save(admin);
    }

    // LOGIN ADMIN
    @Override
    public Admin login(String username, String password) {

        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        System.out.println("RAW: " + password);
        System.out.println("ENCODED DB: " + admin.getPassword());

        // Password Match
        if (!passwordEncoder.matches(password, admin.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return admin;
    }

    // CHECK EMAIL
    @Override
    public boolean existsByEmail(String email) {
        return adminRepository.existsByEmail(email);
    }

    // CHECK USERNAME
    @Override
    public boolean existsByUsername(String username) {
        return adminRepository.existsByUsername(username);
    }

    // GET ALL ADMINS
    @Override
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }
}