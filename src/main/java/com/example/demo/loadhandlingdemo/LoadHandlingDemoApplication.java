package com.example.demo.loadhandlingdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@EnableCaching
public class LoadHandlingDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(LoadHandlingDemoApplication.class, args);
    }
}
