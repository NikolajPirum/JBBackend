package org.example.jbconsultingbackend.admin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AdminServiceImplTest {

    @Mock
    private AdminRepository adminRepository;

    @InjectMocks
    private AdminServiceImpl adminService;

    private AdminModel adminModel;

    @BeforeEach
    void setUp() {
        adminModel = new AdminModel();
        adminModel.setPassword("password");
        adminModel.setUsername("username");
        adminModel.setEmail("email");
    }

    @Test
    void getAdminByUsernameTest(){
        when(adminRepository.findByUsername("username")).thenReturn(adminModel);

        AdminModel adminTest = adminService.getAdminByUsername("username");

        assertEquals("username", adminTest.getUsername());
    }

    @Test
    void loginAdminTest() {
        when(adminRepository.findByUsername("username")).thenReturn(adminModel);

        AdminModel model = new AdminModel();
        model.setUsername("username");
        model.setPassword("password");

        boolean result = adminService.loginAdmin(model);

        assertTrue(result);
    }

    @Test
    void loginAdminTest_WrongPassword() {
        when(adminRepository.findByUsername("username")).thenReturn(adminModel);

        AdminModel model = new AdminModel();
        model.setUsername("username");
        model.setPassword("wrongPassword");

        boolean result = adminService.loginAdmin(model);

        assertFalse(result);
    }
}