package com.college.springdata;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication(scanBasePackages = "com.college")
@EntityScan(basePackages = "com.college.model")
public class Day8SpringDataApplication {
    public static void main(String[] args) {
        SpringApplication.run(Day8SpringDataApplication.class, args);
    }
}
