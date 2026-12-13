package com.example.demo.zajecia3;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PublicController {
    @GetMapping("/api/public")
    public Map<String, String> pub(){
        return Map.of("message", "publiczny");
    }
}
