package org.example.jbconsultingbackend.workshop;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.jbconsultingbackend.Workshop.WorkshopController;
import org.example.jbconsultingbackend.Workshop.WorkshopModel;
import org.example.jbconsultingbackend.Workshop.WorkshopServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(WorkshopController.class)
class WorkshopControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private WorkshopServiceImpl workshopService;

    private WorkshopModel workshop;
    private WorkshopModel workshop2;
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
        workshop2.setName("Åndedrætsøvelser");
        workshop2.setLink("https://www.jb-consulting.dk/");

        workshopModelList.add(workshop);
        workshopModelList.add(workshop2);

    }

    @Test
    void createNewWorkshop() throws Exception{

        Mockito.when(workshopService.createWorkshop(Mockito.any(WorkshopModel.class))).thenReturn(workshop);

        ObjectMapper objectMapper = new ObjectMapper();
        String newWorkshop = objectMapper.writeValueAsString(workshop);

        mockMvc.perform(post("/workshops/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(newWorkshop))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Åndedrætsøvelser"));
    }

    @Test
    void getWorkshops() throws Exception{

        Mockito.when(workshopService.getWorkshops()).thenReturn(workshopModelList);

        ObjectMapper objectMapper = new ObjectMapper();
        String workshops = objectMapper.writeValueAsString(workshopModelList);

        mockMvc.perform(get("/workshops")
                .contentType(MediaType.APPLICATION_JSON)
                .content(workshops))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }


}
