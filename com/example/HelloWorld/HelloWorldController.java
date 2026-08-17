package com.example.HelloWorld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
    @GetMapping("/ping")
    public String ping(){
        return "This is the message from the controller ;) ";
    }

    @GetMapping("/")
    public String hello() {
        return "hello World";
    }

}
