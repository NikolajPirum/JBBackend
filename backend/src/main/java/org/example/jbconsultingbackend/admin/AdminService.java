package org.example.jbconsultingbackend.admin;


import java.util.List;

public interface AdminService {

    void createAdmin(AdminModel admin);

    AdminModel updateAdmin(AdminModel admin);

    void deleteAdmin(AdminModel admin);

    AdminModel getAdminByUsername(String username);

    List<AdminModel> getAllAdmins();

    Boolean loginAdmin(AdminModel admin);
}