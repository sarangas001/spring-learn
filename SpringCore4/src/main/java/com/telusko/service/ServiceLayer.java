package com.telusko.service;

import com.telusko.main.Password;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@Service
public class ServiceLayer {
    public ServiceLayer() {
        System.out.println("Spring created the Service layer");
    }

    @Bean
    public Password getPassowrd() {
        Password passwords = new Password("Passwords");
        return passwords;
    }
}
