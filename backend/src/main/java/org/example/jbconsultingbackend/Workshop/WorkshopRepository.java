package org.example.jbconsultingbackend.Workshop;

import org.apache.catalina.User;
import org.example.jbconsultingbackend.User.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkshopRepository extends JpaRepository<WorkshopModel, Integer> {

    // find all users
    List<WorkshopModel> findAll();

    // find all workshops for a specific user

    List<WorkshopModel> findByUsers(UserModel user);

    // create a workshop
    WorkshopModel save(WorkshopModel workshop);

    // delete a workshop
    void delete(WorkshopModel workshop);

    // find workshop by name
    Optional<WorkshopModel> findByName(String name);

    boolean findById(int id);

}
