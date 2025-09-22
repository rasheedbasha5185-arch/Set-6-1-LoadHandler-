package com.example.demo.loadhandlingdemo.controller;

import com.example.demo.loadhandlingdemo.service.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@RestController
public class LoadController {
    private final ThreadPoolService threadPoolService;
    private final RateLimitService rateLimitService;
    private final CacheService cacheService;
    private final AsyncService asyncService;
    private final BulkheadService bulkheadService;

    public LoadController(ThreadPoolService threadPoolService,
                          RateLimitService rateLimitService,
                          CacheService cacheService,
                          AsyncService asyncService,
                          BulkheadService bulkheadService) {
        this.threadPoolService = threadPoolService;
        this.rateLimitService = rateLimitService;
        this.cacheService = cacheService;
        this.asyncService = asyncService;
        this.bulkheadService = bulkheadService;
    }

    @GetMapping("/thread-pool")
    public String threadPool() throws ExecutionException, InterruptedException {
        return threadPoolService.process();
    }

    @GetMapping("/rate-limit")
    public String rateLimit() {
        return rateLimitService.process();
    }

    @GetMapping("/cache")
    public String cache() throws InterruptedException {
        return cacheService.process();
    }

    @GetMapping("/async")
    public CompletableFuture<String> async() throws InterruptedException {
        return asyncService.process();
    }

    @GetMapping("/bulkhead")
    public String bulkhead() throws InterruptedException {
        return bulkheadService.process();
    }
}
