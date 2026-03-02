package com.example.demo.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

/**
 * Custom health indicator for the demo application.
 * Reports the application health status with additional details.
 */
@Component
public class ApplicationHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        long startTime = System.currentTimeMillis();
        long uptime = startTime / 1000; // Rough uptime calculation
        
        return Health.up()
                .withDetail("application", "Demo Application")
                .withDetail("version", "1.0.0")
                .withDetail("java_version", System.getProperty("java.version"))
                .withDetail("uptime_seconds", uptime)
                .withDetail("status_message", "Application is running successfully with Java 21")
                .build();
    }
}
