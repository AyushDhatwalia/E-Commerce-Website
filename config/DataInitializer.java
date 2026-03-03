package org.example.ecommerce1.config;

import org.example.ecommerce1.Repository.UserRepo;
import org.example.ecommerce1.model.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner seedTestUser(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        return args -> {
            String username = "testuser";
            if (userRepo.findByUsername(username).isEmpty()) {
                User user = new User();
                user.setUsername(username);
                user.setPassword(passwordEncoder.encode("Test@1234"));
                user.setRole("ROLE_USER");
                userRepo.save(user);
                System.out.println("✅ Test user created: testuser / Test@1234");
            } else {
                System.out.println("ℹ️ Test user already exists, skipping seed.");
            }
        };
    }
}
