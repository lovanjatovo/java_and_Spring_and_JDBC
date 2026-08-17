package com.example.HelloWorld;

import com.example.HelloWorld.model.User;
import lombok.AllArgsConstructor;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import com.example.HelloWorld.services.UserService;

import java.util.List;
@AllArgsConstructor
@SpringBootApplication  // assemble le @EnableAutoApplication / @SpringBootApplicationn et @ComponentScan { @RestController / @Service / @Repository }
@RestController
public class UserController {
    private final UserService userService;

    @GetMapping("/users")
    public List<User> listOfUsers(){
        return userService.listOfUsers();
    }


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
}

