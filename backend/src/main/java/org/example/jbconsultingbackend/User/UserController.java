package org.example.jbconsultingbackend.User;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RequestMapping("/users")
@RestController
public class UserController {

    private final UserServiceImpl userServiceImpl;

    public UserController(UserServiceImpl userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }

    @GetMapping("")
    public ResponseEntity<List<UserModel>> getAllUsers() {
        try {
            List<UserModel> users = userServiceImpl.getAllUsers();
            return new ResponseEntity<>(users, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // returnerer en liste med alle med det samme navn
    @GetMapping("/{name}")
    public ResponseEntity<List<UserModel>> getUsers(@PathVariable String name) {
        try {
            List<UserModel> users = userServiceImpl.getUsersByName(name);
            if (users.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null); //fejl 500
        }
    }

    @PostMapping("/register")
    public ResponseEntity<UserModel> registerUser(@RequestBody UserModel user) {
        try {
            UserModel createdUser = userServiceImpl.registerUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }


    // Hvis man i fremtiden skal kunne slette en bruger?
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable int id) {
        try {
            userServiceImpl.deleteUserById(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // 204
        } catch (EmptyResultDataAccessException e) {
            return ResponseEntity.notFound().build(); //404
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); //500
        }
    }
}
