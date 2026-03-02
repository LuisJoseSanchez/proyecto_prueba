package com.example.demo.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * API Controller for the demo application.
 * Provides RESTful endpoints for application interaction.
 */
@RestController
@RequestMapping("/api")
public class ApiController {

    /**
     * Get application status
     */
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("status", "UP");
        status.put("timestamp", LocalDateTime.now());
        status.put("application", "Demo App");
        status.put("java_version", System.getProperty("java.version"));
        return ResponseEntity.ok(status);
    }

    /**
     * Get application info
     */
    @GetMapping("/info")
    public ResponseEntity<Map<String, String>> getInfo() {
        Map<String, String> info = new HashMap<>();
        info.put("name", "Demo Application");
        info.put("version", "1.0.0");
        info.put("description", "Spring Boot 3.2 application running on Java 21");
        info.put("java_runtime", System.getProperty("java.runtime.name"));
        info.put("os_name", System.getProperty("os.name"));
        return ResponseEntity.ok(info);
    }

    /**
     * Ping endpoint for connectivity check
     */
    @PostMapping("/ping")
    public ResponseEntity<Map<String, String>> ping() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Pong!");
        response.put("timestamp", LocalDateTime.now().toString());
        return ResponseEntity.ok(response);
    }
}
