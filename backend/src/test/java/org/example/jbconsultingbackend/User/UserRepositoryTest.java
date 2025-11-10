package org.example.jbconsultingbackend.User;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;



import static org.junit.jupiter.api.Assertions.*;

// sætter en in-memory db op (H2)
@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository; //vi injecter repositoriet, så vi kan teste det direkte

    private UserModel user;

    @BeforeEach
    void setUp() {
        // arrange - opretter og gemmer en testbruger i db
        user = new UserModel();
        user.setName("Lars");
        user.setEmail("lars@gmail.com");

        userRepository.save(user); // gemmer user i H2 db
    }

    @Test
    void findUserByEmailAndReturnTheCorrectUser() {
        // act - henter testbrugeren fra db vha. email
        UserModel correctUser = userRepository.findUserByEmail("lars@gmail.com");

        // assert - tjekker at testbrugeren ikke er null og har det rigtige navn
        assertNotNull(correctUser);
        assertEquals("Lars", correctUser.getName());
    }
}