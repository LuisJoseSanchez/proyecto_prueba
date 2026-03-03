package com.example.demo.rockets;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RocketDataLoader implements CommandLineRunner {
    private final RocketService service;

    public RocketDataLoader(RocketService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) throws Exception {
        service.create(new RocketRequest("Falcon 1", RocketRange.ORBITAL, 2));
        service.create(new RocketRequest("Starship", RocketRange.MARS, 10));
    }
}