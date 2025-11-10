package org.example.jbconsultingbackend.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    private AdminRepository adminRepository;

    AdminServiceImpl(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public void createAdmin(AdminModel admin) {
        adminRepository.save(admin);
    }

    @Override
    public AdminModel updateAdmin(AdminModel admin) {
        return null;
    }

    @Override
    public void deleteAdmin(AdminModel admin) {}

    @Override
    public AdminModel getAdminByUsername(String username) {
        try {
            return adminRepository.findByUsername(username);
        }
        catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<AdminModel> getAllAdmins() {
        return List.of();
    }

    @Override
    public Boolean loginAdmin(AdminModel admin) {
        try {
            AdminModel model = getAdminByUsername(admin.getUsername());
            if (model != null && model.getPassword().equals(admin.getPassword())) {
                return true;
            } else
                return false;
        }
        catch (Exception e) {
            return false;
        }
    }
}
