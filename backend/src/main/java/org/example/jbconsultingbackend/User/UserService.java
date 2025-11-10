package org.example.jbconsultingbackend.User;

import java.util.List;

public interface UserService {

    List<UserModel> getAllUsers();

    List<UserModel> getUsersByName(String name);

    UserModel getUserById(int id);

    UserModel getUserByEmail(String email);

    UserModel registerUser(UserModel user);

    void deleteUserById(int id);

}





