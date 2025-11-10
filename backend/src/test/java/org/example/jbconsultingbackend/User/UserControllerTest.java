package org.example.jbconsultingbackend.User;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserServiceImpl userServiceImpl;

    private List<UserModel> users;

    @BeforeEach
    void setUp() {
        UserModel user1 = new UserModel();
        user1.setName("Lars");
        user1.setEmail("lars@gmail.com");

        UserModel user2 = new UserModel();
        user2.setName("Helle");
        user2.setEmail("helle@gmail.com");

        users = List.of(user1, user2);
    }


    @Test
    void getAllUsers() throws Exception {
        // arrange - mocker service til at returnere vores testbrugere
        when(userServiceImpl.getAllUsers()).thenReturn(users);

        // act + assert - vi kalder controller endpoint og tjekker svar
        mockMvc.perform(get("/users"))
                .andExpect(status().isOk()) // assert - statuskoden 200
                .andExpect(jsonPath("$.size()").value(2)) // assert - derkommer to brugere
                .andExpect(jsonPath("$[0].name").value("Lars")) // assert - første navn er korrekt
                .andExpect(jsonPath("$[1].name").value("Helle")); // assert - andet navn er korrekt
    }

}