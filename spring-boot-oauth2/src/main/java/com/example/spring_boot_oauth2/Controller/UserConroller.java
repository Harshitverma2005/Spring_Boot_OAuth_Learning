package com.example.spring_boot_oauth2.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserConroller {

    @GetMapping("/hello")
    public String greet()
    {
        return "Shree Radha";
    }
}
