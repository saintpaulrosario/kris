package com.saint.kris.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AccountStatusUserDetailsChecker;
import org.springframework.security.core.userdetails.UserDetailsChecker;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.filter.UrlHandlerFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SecurityConfiguration {

    @Bean
    public PasswordEncoder passwordEncoder() {
        int saltLength = 16;      // 16 bytes
        int hashLength = 32;      // 32 bytes
        int parallelism = 1;      // currently only 1 thread supported by JVM
        int memoryInKb = 65536;   // 64 MB
        int iterations = 3;       // number of iterations

        return new Argon2PasswordEncoder(saltLength, hashLength, parallelism, memoryInKb, iterations);
    }

    @Bean
    public UserDetailsChecker userDetailsChecker(){
        return new AccountStatusUserDetailsChecker();
    }

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**").allowedOrigins("*");
            }
        };
    }

    @Bean
    public UrlHandlerFilter trailingSlashHandler() {
        return UrlHandlerFilter
                .trailingSlashHandler("/**")
                .wrapRequest()
                .build();
    }
}
