package com.example.demo.rockets;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RocketRequest {
    @NotBlank
    private String name;

    @NotNull
    private RocketRange range;

    @Min(1)
    @Max(10)
    private int capacity;

    public RocketRequest() {
    }

    public RocketRequest(String name, RocketRange range, int capacity) {
        this.name = name;
        this.range = range;
        this.capacity = capacity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RocketRange getRange() {
        return range;
    }

    public void setRange(RocketRange range) {
        this.range = range;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}