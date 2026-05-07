package com.example.authapp;

import com.example.authapp.entity.User;
import com.example.authapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class AuthappApplication {
    public static void main(String[] args) {
        SpringApplication.run(AuthappApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByEmail("admin@gmail.com").isEmpty()) {
                repo.save(new User(
                        "Admin",
                        "admin@gmail.com",
                        encoder.encode("admin123"),
                        "ADMIN"
                ));
            }
        };
    }
}
