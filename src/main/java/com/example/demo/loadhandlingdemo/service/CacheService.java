package com.example.demo.loadhandlingdemo.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class CacheService {
    @Cacheable("heavyTask")
    public String process() throws InterruptedException {
        Thread.sleep(2000);
        return "Computed result: " + new Random().nextInt(1000);
    }
}
