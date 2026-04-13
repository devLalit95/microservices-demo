package com.example.microA.service;

import com.example.microA.entity.ExchangeLog;
import com.example.microA.repository.ExchangeLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class ServiceAClient {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ExchangeLogRepository logRepository;

    @Value("${service.b.url}")
    private String serviceBUrl;

    public Map<String, Object> checkServiceBStatus() {
        Map<String, Object> result = new HashMap<>();
        try {
            ResponseEntity<Map> response = restTemplate.getForEntity(
                    serviceBUrl + "/api/service-b/status",
                    Map.class
            );
            result.put("status", "ONLINE");
            result.put("details", response.getBody());
        } catch (Exception e) {
            result.put("status", "OFFLINE");
            result.put("error", e.getMessage());
        }
        return result;
    }

    public ExchangeLog sendDataToServiceB(String message) {
        Map<String, String> data = new HashMap<>();
        data.put("message", message);
        data.put("source", "Service A");

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(
                    serviceBUrl + "/api/service-b/data",
                    data,
                    Map.class
            );

            ExchangeLog log = new ExchangeLog(
                    "ONLINE",
                    message,
                    "Data sent successfully to Service B"
            );
            return logRepository.save(log);
        } catch (Exception e) {
            ExchangeLog log = new ExchangeLog(
                    "OFFLINE",
                    message,
                    "Failed to send data: " + e.getMessage()
            );
            return logRepository.save(log);
        }
    }
}