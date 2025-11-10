package org.example.jbconsultingbackend.workshop;

import org.example.jbconsultingbackend.Workshop.WorkshopController;
import org.example.jbconsultingbackend.Workshop.WorkshopModel;
import org.example.jbconsultingbackend.Workshop.WorkshopRepository;
import org.example.jbconsultingbackend.Workshop.WorkshopServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
class WorkshopServiceImplTest {

    @Mock
    WorkshopRepository workshopRepository;

    @InjectMocks
    WorkshopServiceImpl workshopService;

    private WorkshopModel workshop;
    private WorkshopModel workshop2;
    private List<WorkshopModel> workshopModelList = new ArrayList<>();

    @BeforeEach
    void setUp(){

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

        workshopModelList.add(workshop);
        workshopModelList.add(workshop2);
    }

    @Test
    void getWorkshopsByName() throws Exception{

        Mockito.when(workshopRepository.findByName("Kort")).thenReturn(Optional.ofNullable(workshop2));

        WorkshopModel workshop = workshopService.getWorkshopByName("Kort");

        assertEquals("Kort", workshop.getName());

    }

    @Test
    void createWorkshop() throws Exception{

        Mockito.when(workshopRepository.save(workshop)).thenReturn(workshop);

        WorkshopModel newWorkshop = workshopService.createWorkshop(workshop);

        assertEquals(newWorkshop.getName(), workshop.getName());
        Mockito.verify(workshopRepository, times(1)).save(workshop);

    }

    @Test
    void getWorkshops() throws Exception{

        Mockito.when(workshopRepository.findAll()).thenReturn(workshopModelList);

        List<WorkshopModel> workshops = workshopService.getWorkshops();

        assertEquals(workshops.size(), workshopModelList.size());
        Mockito.verify(workshopRepository, times(1)).findAll();


    }




}
