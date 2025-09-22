package com.example.demo.loadhandlingdemo.service;

import org.springframework.stereotype.Service;
import java.util.concurrent.*;

@Service
public class ThreadPoolService {
    private final ExecutorService executorService;
    public ThreadPoolService() {
        this.executorService = Executors.newFixedThreadPool(5);
    }
    public String process() throws ExecutionException, InterruptedException {
        Callable<String> task = () -> {
            Thread.sleep(1000);
            return "Processed by ThreadPool: " + Thread.currentThread().getName();
        };
        Future<String> future = executorService.submit(task);
        return future.get();
    }
}
