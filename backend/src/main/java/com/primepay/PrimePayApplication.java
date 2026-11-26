package com.primepay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PrimePayApplication {
    public static void main(String[] args) {
        SpringApplication.run(PrimePayApplication.class, args);
    }
}
