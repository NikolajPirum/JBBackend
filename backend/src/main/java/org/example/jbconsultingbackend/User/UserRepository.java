package org.example.jbconsultingbackend.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<UserModel, Integer> {

    List<UserModel> findByName(String name);

    UserModel findUserByEmail(String email);

}
