package repairsiteproject.rahul.repairsite.service;

import repairsiteproject.rahul.repairsite.dto.AdminDTO;
import repairsiteproject.rahul.repairsite.model.Admin;

import java.util.List;

public interface AdminService {

    Admin registerAdmin(AdminDTO adminDTO);

    Admin login(String username, String password);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    List<Admin> getAllAdmins();
}