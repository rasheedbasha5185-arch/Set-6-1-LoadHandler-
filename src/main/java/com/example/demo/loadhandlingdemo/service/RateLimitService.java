package com.example.demo.loadhandlingdemo.service;

import org.springframework.stereotype.Service;

@Service
public class RateLimitService {
    private int counter = 0;
    private final int LIMIT = 5;
    public synchronized String process() {
        if (counter >= LIMIT) return "Rate limit exceeded. Try later!";
        counter++;
        return "Request allowed: " + counter;
    }
}
