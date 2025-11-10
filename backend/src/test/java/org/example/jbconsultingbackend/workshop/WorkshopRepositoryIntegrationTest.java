package org.example.jbconsultingbackend.workshop;


import org.example.jbconsultingbackend.User.UserModel;
import org.example.jbconsultingbackend.User.UserRepository;
import org.example.jbconsultingbackend.Workshop.WorkshopModel;
import org.example.jbconsultingbackend.Workshop.WorkshopRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
class WorkshopRepositoryIntegrationTest {

    @Autowired
    WorkshopRepository workshopRepository;

    @Autowired
    UserRepository userRepository;

    // evt fjern private
    private WorkshopModel workshop;
    private WorkshopModel workshop2;
    private UserModel user;
    private List<WorkshopModel> workshopModelList = new ArrayList<>();


    @BeforeEach
    public void setUp() {
        workshop = new WorkshopModel();
        workshop.setAddress("Århusgade, 2");
        workshop.setDescription("En workshop der foregår på Århusgade");
        workshop.setName("Åndedrætsøvelser");
        workshop.setLink("https://www.jb-consulting.dk/");


        workshop2 = new WorkshopModel();
        workshop2.setAddress("Århusgade, 2");
        workshop2.setDescription("En workshop der foregår på Århusgade");
        workshop2.setName("Kort");
        workshop2.setLink("https://www.jb-consulting.dk/");

        user = new UserModel();
        user.setWorkshops(workshopModelList);
        user.setName("Hans");
        user.setEmail("Hans@gmail.com");
        user.setPhone(42424242);

        workshopModelList.add(workshop);
        workshopModelList.add(workshop2);
        workshopRepository.saveAll(workshopModelList);
        userRepository.save(user);

    }

    @Test
    void findAllWorkshops(){

        List<WorkshopModel> workshops = workshopRepository.findAll();

        assertEquals(workshops.size(), workshopModelList.size());

    }

    @Test
    void findWorkshopByName(){

        Optional<WorkshopModel> workshops = workshopRepository.findByName("Kort");

        assertEquals("Kort", workshops.get().getName());

    }

    @Test
    void findWorkshopsByUser(){

        List<WorkshopModel> workshops = workshopRepository.findByUsers(user);

        assertEquals(workshops.size(), workshopModelList.size());

    }








    }
