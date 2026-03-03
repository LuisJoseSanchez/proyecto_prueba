package com.example.demo.rockets;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/rockets")
public class RocketController {
    private final RocketService service;

    public RocketController(RocketService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Rocket create(@Valid @RequestBody final RocketRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<Rocket> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public Rocket get(@PathVariable final Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public Rocket update(@PathVariable final Long id, @Valid @RequestBody final RocketRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable final Long id) {
        service.delete(id);
    }
}