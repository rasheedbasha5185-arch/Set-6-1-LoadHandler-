package com.example.demo.loadhandlingdemo.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;

@Service
public class AsyncService {
    @Async
    public CompletableFuture<String> process() throws InterruptedException {
        Thread.sleep(1500);
        return CompletableFuture.completedFuture("Processed asynchronously by " + Thread.currentThread().getName());
    }
}
