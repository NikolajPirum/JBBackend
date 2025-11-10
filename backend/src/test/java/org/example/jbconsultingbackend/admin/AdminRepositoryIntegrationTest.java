package org.example.jbconsultingbackend.admin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AdminRepositoryIntegrationTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private AdminRepository adminRepository;

    AdminModel admin;

    @BeforeEach
    void setUp() {
        admin = new AdminModel();
        admin.setUsername("admin");
        admin.setPassword("admin");
        //Persist gør vores AdminModel klar til at blive tilføjet til databasen og Flush sender den afsted
        //Sikre at vores test admin eksistere i H2 databasen som @DataJpaTest bruger
        //så vi kan teste mod det.
        entityManager.persist(admin);
        entityManager.flush();
    }

    @Test
    void findByUsername() {
        AdminModel admin = adminRepository.findByUsername("admin");

        assertNotNull(admin);
        assertEquals("admin", admin.getUsername());
    }
}