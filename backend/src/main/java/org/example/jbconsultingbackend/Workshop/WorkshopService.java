package org.example.jbconsultingbackend.Workshop;

import org.example.jbconsultingbackend.User.UserModel;

import java.util.List;

public interface WorkshopService {

    List<WorkshopModel> getWorkshops();

    List<WorkshopModel> getWorkshopsByUsers(UserModel user);

    WorkshopModel createWorkshop(WorkshopModel workshop);

    void deleteWorkshop(WorkshopModel workshop);

    WorkshopModel getWorkshopByName(String name);

}
