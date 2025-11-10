package org.example.jbconsultingbackend.Workshop;

import org.example.jbconsultingbackend.User.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkshopServiceImpl implements WorkshopService {

    private WorkshopRepository workshopRepository;

    @Autowired
    public WorkshopServiceImpl(WorkshopRepository workshopRepository){
        this.workshopRepository = workshopRepository;
    }

    @Override
    public List<WorkshopModel> getWorkshops() {
        return workshopRepository.findAll();
    }

    @Override
    public List<WorkshopModel> getWorkshopsByUsers(UserModel user) {
        if (user == null) {
            throw new IllegalArgumentException("Could not find users for workshop");
        }
        return workshopRepository.findByUsers(user);
    }


    @Override
    public WorkshopModel createWorkshop(WorkshopModel workshop) {
        return workshopRepository.save(workshop);
    }

    @Override
    public void deleteWorkshop(WorkshopModel workshop) {
        if(workshopRepository.findById(workshop.getId())){
            workshopRepository.delete(workshop);
        }else{
            throw new IllegalArgumentException("Workshop with id " + workshop.getId() + " not found");
        }
    }

    @Override
    public WorkshopModel getWorkshopByName(String name) {
        return workshopRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Workshop not found with name: " + name));
    }
}
