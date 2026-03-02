package com.example.demo.rockets;

public class Rocket {
    private Long id;
    private String name;
    private RocketRange range;
    private int capacity;

    public Rocket() {
    }

    public Rocket(Long id, String name, RocketRange range, int capacity) {
        this.id = id;
        this.name = name;
        this.range = range;
        this.capacity = capacity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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