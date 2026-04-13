package com.example.microA.controller;

import com.example.microA.entity.ExchangeLog;
import com.example.microA.repository.ExchangeLogRepository;
import com.example.microA.service.ServiceAClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/service-a")
public class ServiceAController {

    @Autowired
    private ServiceAClient serviceAClient;

    @Autowired
    private ExchangeLogRepository logRepository;

    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("service", "Service A (Main Service)");
        status.put("status", "ONLINE");
        status.put("port", 8080);
        status.put("database", "servicea_db");
        return ResponseEntity.ok(status);
    }

    @GetMapping("/check-service-b")
    public ResponseEntity<Map<String, Object>> checkServiceB() {
        Map<String, Object> response = serviceAClient.checkServiceBStatus();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/exchange-data")
    public ResponseEntity<ExchangeLog> exchangeData(@RequestBody Map<String, String> request) {
        String message = request.getOrDefault("message", "Hello from Service A");
        ExchangeLog log = serviceAClient.sendDataToServiceB(message);
        return ResponseEntity.ok(log);
    }

    @GetMapping("/exchange-logs")
    public ResponseEntity<List<ExchangeLog>> getAllExchangeLogs() {
        return ResponseEntity.ok(logRepository.findAll());
    }
}