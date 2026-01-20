package com.example.revision;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class revision {
    @GetMapping("/")
    public String hello(){
        return "Hello World";
    }
}
