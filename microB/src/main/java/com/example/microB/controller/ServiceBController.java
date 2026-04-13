package com.example.microB.controller;

import com.example.microB.entity.DataRecord;
import com.example.microB.repository.DataRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/service-b")
public class ServiceBController {

    @Autowired
    private DataRecordRepository repository;

    // GET endpoint for status
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("service", "Service B");
        status.put("status", "ONLINE");
        status.put("port", 8081);
        status.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.ok(status);
    }

    // Alternative: HEAD endpoint (optional)
    @RequestMapping(value = "/status", method = RequestMethod.HEAD)
    public ResponseEntity<Void> getStatusHead() {
        return ResponseEntity.ok().build();
    }

    // POST endpoint for data
    @PostMapping("/data")
    public ResponseEntity<DataRecord> receiveData(@RequestBody Map<String, String> data) {
        DataRecord record = new DataRecord(
                data.get("message"),
                data.get("source")
        );
        DataRecord saved = repository.save(record);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET endpoint for all data
    @GetMapping("/data")
    public ResponseEntity<List<DataRecord>> getAllData() {
        return ResponseEntity.ok(repository.findAll());
    }

    // Health check endpoint (simple)
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Service B is running");
    }
}