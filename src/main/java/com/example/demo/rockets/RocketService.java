package com.example.demo.rockets;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class RocketService {
    private final Map<Long, Rocket> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Rocket create(RocketRequest request) {
        Long id = idGenerator.getAndIncrement();
        Rocket rocket = new Rocket(id, request.getName(), request.getRange(), request.getCapacity());
        store.put(id, rocket);
        return rocket;
    }

    public List<Rocket> list() {
        return new ArrayList<>(store.values());
    }

    public Rocket get(Long id) {
        Rocket rocket = store.get(id);
        if (rocket == null) {
            throw new ResponseStatusException(NOT_FOUND, "Rocket not found");
        }
        return rocket;
    }

    public Rocket update(Long id, RocketRequest request) {
        Rocket existing = get(id); // will throw if not present
        existing.setName(request.getName());
        existing.setRange(request.getRange());
        existing.setCapacity(request.getCapacity());
        return existing;
    }

    public void delete(Long id) {
        if (store.remove(id) == null) {
            throw new ResponseStatusException(NOT_FOUND, "Rocket not found");
        }
    }
}