package com.smartmobility.paymentservice.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @GetMapping("/health")
    public String health() {
        return "Payment Service is UP and running!";
    }

    @GetMapping("/info")
    public String info() {
        return "Payment Service - Smart Mobility Platform";
    }

    @PostMapping("/process")
    public Map<String, Object> processPayment(@RequestBody Map<String, Object> paymentRequest) {
        Map<String, Object> response = new HashMap<>();
        String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        
        response.put("transactionId", transactionId);
        response.put("rideId", paymentRequest.get("rideId"));
        response.put("amount", paymentRequest.get("amount"));
        response.put("currency", "USD");
        response.put("status", "SUCCESS");
        response.put("paymentMethod", paymentRequest.get("paymentMethod"));
        response.put("message", "Payment processed successfully");
        response.put("timestamp", System.currentTimeMillis());
        
        return response;
    }

    @GetMapping("/status/{transactionId}")
    public Map<String, Object> getPaymentStatus(@PathVariable String transactionId) {
        Map<String, Object> response = new HashMap<>();
        response.put("transactionId", transactionId);
        response.put("status", "COMPLETED");
        response.put("amount", 25.50);
        response.put("currency", "USD");
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }

    @PostMapping("/refund")
    public Map<String, Object> refundPayment(@RequestBody Map<String, Object> refundRequest) {
        Map<String, Object> response = new HashMap<>();
        String refundId = "REF-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        
        response.put("refundId", refundId);
        response.put("transactionId", refundRequest.get("transactionId"));
        response.put("amount", refundRequest.get("amount"));
        response.put("status", "REFUNDED");
        response.put("message", "Refund processed successfully");
        response.put("timestamp", System.currentTimeMillis());
        
        return response;
    }
}
