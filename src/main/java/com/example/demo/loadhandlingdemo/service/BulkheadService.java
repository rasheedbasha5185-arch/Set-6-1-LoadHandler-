package com.example.demo.loadhandlingdemo.service;

import org.springframework.stereotype.Service;
import java.util.concurrent.Semaphore;

@Service
public class BulkheadService {
    private final Semaphore semaphore = new Semaphore(3);
    public String process() throws InterruptedException {
        if (!semaphore.tryAcquire()) return "System busy, please try later.";
        try {
            Thread.sleep(1000);
            return "Processed under bulkhead by " + Thread.currentThread().getName();
        } finally {
            semaphore.release();
        }
    }
}
