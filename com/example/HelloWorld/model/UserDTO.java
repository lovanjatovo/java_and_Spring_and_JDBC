package com.example.HelloWorld.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
@Data
@AllArgsConstructor

public class UserDTO {
    private int id;
    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private UserStatus status;

    private boolean isEnabled(UserDTO me){
        if ( me.getStatus() == UserStatus.NOT_ACTIVE){
            return false;
        }
        return true;
    }
}
