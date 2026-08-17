package com.example.HelloWorld.model;

import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Builder
@Component

public class Tag {
    private String id;
    private String name;

}
