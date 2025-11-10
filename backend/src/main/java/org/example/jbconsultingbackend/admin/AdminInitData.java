package org.example.jbconsultingbackend.admin;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AdminInitData implements CommandLineRunner {

    private AdminService adminService;

    public AdminInitData(AdminService adminService) {
        this.adminService = adminService;
    }

    @Override
    public void run(String... args) throws Exception {

        AdminModel adminModel = new AdminModel();
        adminModel.setEmail("admin@admin.com");
        adminModel.setPassword("admin");
        adminModel.setUsername("admin");

        adminService.createAdmin(adminModel);

    }

}
