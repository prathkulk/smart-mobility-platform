package com.smartmobility.rideservice.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/ride")
public class RideController {

    @GetMapping("/health")
    public String health() {
        return "Ride Service is UP and running!";
    }

    @GetMapping("/info")
    public String info() {
        return "Ride Service - Smart Mobility Platform";
    }

    @PostMapping("/request")
    public Map<String, Object> requestRide(@RequestBody Map<String, Object> rideRequest) {
        Map<String, Object> response = new HashMap<>();
        response.put("rideId", "RIDE-" + System.currentTimeMillis());
        response.put("status", "REQUESTED");
        response.put("pickup", rideRequest.get("pickup"));
        response.put("destination", rideRequest.get("destination"));
        response.put("message", "Ride request received. Finding nearby vehicles...");
        return response;
    }

    @GetMapping("/status/{rideId}")
    public Map<String, Object> getRideStatus(@PathVariable String rideId) {
        Map<String, Object> response = new HashMap<>();
        response.put("rideId", rideId);
        response.put("status", "IN_PROGRESS");
        response.put("driver", "John Doe");
        response.put("vehicleNumber", "ABC-1234");
        response.put("eta", "5 minutes");
        return response;
    }
}
