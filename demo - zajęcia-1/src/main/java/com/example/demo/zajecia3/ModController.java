package com.example.demo.zajecia3;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ModController {

    @GetMapping("/api/mod")
    @PreAuthorize("hasAnyRole('ADMIN', 'MOD')")
    public String lks(){
        return "Kocham koks";
    }
}
