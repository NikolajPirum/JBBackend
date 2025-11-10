package org.example.jbconsultingbackend.User;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public List<UserModel> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public List<UserModel> getUsersByName(String name) {
        return userRepository.findByName(name);
    }

    @Override
    public UserModel getUserById(int id) {
        return userRepository.findById(id)
                .orElse(null); // måske hellere en exception?
    }

    @Override
    public UserModel getUserByEmail(String email) {
        return userRepository.findUserByEmail(email);
    }

    @Override
    public UserModel registerUser(UserModel user) {
        return userRepository.save(user);
    }

    @Override
    public void deleteUserById(int id) {
        userRepository.deleteById(id);
    }

}
