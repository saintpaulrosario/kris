package com.saint.kris;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class KrisApplication {

    public static void main(String[] args) {
        SpringApplication.run(KrisApplication.class, args);
    }

}
