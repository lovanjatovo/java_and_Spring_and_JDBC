package com.example.HelloWorld;

import com.example.HelloWorld.model.User;
import com.example.HelloWorld.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import com.example.HelloWorld.services.UserService;

import java.util.List;
@AllArgsConstructor
@SpringBootApplication  // assemble le @EnableAutoApplication / @SpringBootApplicationn et @ComponentScan { @RestController / @Service / @Repository }
@RestController
public class UserController {
    private final UserRepository user;

    // pour afficher les users sans leurs notes , on utilise DTO : un objet simplifie de User (user sans note ou sans email par exemple)
    @GetMapping("/users")
    public List<User> listOfUsers(){
        return user.getAllUsers();
    }

    /*
    @PostMapping("/users")
    public boolean createUser(){
        return true;
    }


    @PutMapping("/users/:id")
    public boolean putUser(){
        return true;
    }


    @PatchMapping("/users/:id")
    public boolean patchUser(){
        return true;
    }


    @DeleteMapping("/users/:id")
    public boolean deleteUser(){
        return true;
    }
     */
}

