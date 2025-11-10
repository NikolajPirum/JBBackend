package org.example.jbconsultingbackend.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/admin")
public class AdminController {

    private AdminServiceImpl adminService;

    public AdminController(AdminServiceImpl adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/login")
    public ResponseEntity<Boolean> login(@RequestBody AdminModel admin) {
        try {
            Boolean response = adminService.loginAdmin(admin);

            if (response) {
                return ResponseEntity.status(200).body(response);
            } else {
                return ResponseEntity.status(401).body(response);
            }
        }
        catch (Exception e) {
            return ResponseEntity.status(500).body(false);
        }
    }
}