package org.example.jbconsultingbackend.admin;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AdminController.class)
class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AdminServiceImpl adminService;

    private AdminModel adminModel;

    @BeforeEach
    public void setUp() {
        adminModel = new AdminModel();
        adminModel.setUsername("admin");
        adminModel.setPassword("admin");
        adminModel.setEmail("admin@example.com");
    }


    @Test
    public void loginAdmin_succes() throws Exception {
        when(adminService.loginAdmin(any(AdminModel.class))).thenReturn(true);


        ObjectMapper objectMapper = new ObjectMapper();
        String adminJson = objectMapper.writeValueAsString(adminModel);

        mockMvc.perform(post("/admin/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(adminJson))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }


    @Test
    public void loginAdmin_failed() throws Exception {
        when(adminService.loginAdmin(any(AdminModel.class))).thenReturn(false);

        ObjectMapper objectMapper = new ObjectMapper();
        String adminJson = objectMapper.writeValueAsString(adminModel);

        mockMvc.perform(post("/admin/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(adminJson))
                .andExpect(status().isUnauthorized())
                .andExpect(content().string("false"));
    }
}