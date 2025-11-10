package org.example.jbconsultingbackend.User;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class) //tilføjer Mockito's funktioner, så vi kan bruge @Mock og @InjectMocks
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userServiceImpl;

    private List<UserModel> users;

    @BeforeEach
    void setUp() {
        // arrange - tilføjer testbrugere til listen
        UserModel user1 = new UserModel();
        user1.setName("Lars");
        user1.setEmail("lars@gmail.com");
        user1.setPhone(31127788);

        UserModel user2 = new UserModel();
        user2.setName("Helle");
        user2.setEmail("helle@gmail.com");
        user2.setPhone(48127688);

        users = List.of(user1, user2);
    }

    @Test
    void getAllUsers() {
        // arrange - definerer hvad der ksal ske når userRepository.findAll() bliver kaldt
        when(userRepository.findAll()).thenReturn(users);

        // act - her kalder vi den metode som skal testes fra Serviceklassen
        List<UserModel> allUsers = userServiceImpl.getAllUsers();

        // assert - sikrer at resultatet matcher det forventede
        assertEquals(users, allUsers);

    }
}