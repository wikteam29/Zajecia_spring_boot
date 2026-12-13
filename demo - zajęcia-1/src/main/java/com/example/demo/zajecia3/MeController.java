package com.example.demo.zajecia3;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MeController {

    @GetMapping("/api/me")
    public Map<String, String> hello(Authentication authentication){
        return Map.of("user", authentication.getName());
    }
}
