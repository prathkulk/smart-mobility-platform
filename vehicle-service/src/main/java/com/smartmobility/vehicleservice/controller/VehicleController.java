package com.smartmobility.vehicleservice.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/vehicle")
public class VehicleController {

    @GetMapping("/health")
    public String health() {
        return "Vehicle Service is UP and running!";
    }

    @GetMapping("/info")
    public String info() {
        return "Vehicle Service - Smart Mobility Platform";
    }

    @GetMapping("/available")
    public Map<String, Object> getAvailableVehicles(@RequestParam(required = false) String location) {
        Map<String, Object> response = new HashMap<>();
        List<Map<String, Object>> vehicles = new ArrayList<>();
        
        Map<String, Object> vehicle1 = new HashMap<>();
        vehicle1.put("vehicleId", "VEH-001");
        vehicle1.put("type", "Sedan");
        vehicle1.put("driver", "John Doe");
        vehicle1.put("licensePlate", "ABC-1234");
        vehicle1.put("rating", 4.8);
        vehicle1.put("distance", "0.5 km");
        vehicles.add(vehicle1);
        
        Map<String, Object> vehicle2 = new HashMap<>();
        vehicle2.put("vehicleId", "VEH-002");
        vehicle2.put("type", "SUV");
        vehicle2.put("driver", "Jane Smith");
        vehicle2.put("licensePlate", "XYZ-5678");
        vehicle2.put("rating", 4.9);
        vehicle2.put("distance", "1.2 km");
        vehicles.add(vehicle2);
        
        response.put("location", location != null ? location : "Current Location");
        response.put("availableVehicles", vehicles);
        response.put("count", vehicles.size());
        return response;
    }

    @GetMapping("/location/{vehicleId}")
    public Map<String, Object> getVehicleLocation(@PathVariable String vehicleId) {
        Map<String, Object> response = new HashMap<>();
        response.put("vehicleId", vehicleId);
        response.put("latitude", 37.7749);
        response.put("longitude", -122.4194);
        response.put("status", "AVAILABLE");
        response.put("lastUpdated", new Date());
        return response;
    }

    @PutMapping("/{vehicleId}/status")
    public Map<String, Object> updateVehicleStatus(@PathVariable String vehicleId, @RequestBody Map<String, String> statusUpdate) {
        Map<String, Object> response = new HashMap<>();
        response.put("vehicleId", vehicleId);
        response.put("status", statusUpdate.get("status"));
        response.put("message", "Vehicle status updated successfully");
        return response;
    }
}
