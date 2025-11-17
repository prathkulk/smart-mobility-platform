package com.smartmobility.userservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class HealthController {

    @GetMapping("/health")
    public String health() {
        return "User Service is UP and running!";
    }

    @GetMapping("/info")
    public String info() {
        return "User Service - Smart Mobility Platform";
    }
}
