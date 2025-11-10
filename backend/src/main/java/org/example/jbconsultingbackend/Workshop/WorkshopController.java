package org.example.jbconsultingbackend.Workshop;


import org.apache.coyote.Response;
import org.example.jbconsultingbackend.User.UserModel;
import org.example.jbconsultingbackend.User.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/workshops")
public class WorkshopController {

    private final WorkshopServiceImpl workshopServiceImpl;

    @Autowired
    public WorkshopController(WorkshopServiceImpl workshopServiceImpl) {
        this.workshopServiceImpl = workshopServiceImpl;
    }

    @GetMapping("")
    public ResponseEntity<List<WorkshopModel>> getWorkshops(){
        try {
            List<WorkshopModel> workshops = workshopServiceImpl.getWorkshops();
            return ResponseEntity.ok(workshops);

        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<WorkshopModel> getWorkshopByName(@PathVariable String name){
        try {
            WorkshopModel workshop = workshopServiceImpl.getWorkshopByName(name);
            return ResponseEntity.ok(workshop);
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping("/user")
    public ResponseEntity<List<WorkshopModel>> getWorkshopByUsers(@RequestBody UserModel user){
        try{
            List<WorkshopModel> workshops = workshopServiceImpl.getWorkshopsByUsers(user);
            return ResponseEntity.ok(workshops);
        }catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }



    @PostMapping("/create")
    public ResponseEntity<WorkshopModel> createWorkshop(@RequestBody WorkshopModel workshop){
        try{
            workshopServiceImpl.createWorkshop(workshop);
            return ResponseEntity.ok(workshop);
        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<WorkshopModel> deleteWorkshop(@RequestBody WorkshopModel workshop){
        try {
            workshopServiceImpl.deleteWorkshop(workshop);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }



}
