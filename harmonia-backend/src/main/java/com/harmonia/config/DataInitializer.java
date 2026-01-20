package com.harmonia.config;

import com.harmonia.entity.User;
import com.harmonia.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            // Vérifier si l'utilisateur admin existe déjà
            if (userRepository.findByEmail("admin@harmonia.com").isEmpty()) {
                // Créer un utilisateur admin par défaut
                User admin = new User();
                admin.setFirstname("Admin");
                admin.setLastname("User");
                admin.setEmail("admin@harmonia.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setAddress("123 Rue de hwass");
                admin.setPhone("+216 20 00 96 95");
                admin.setAdvisorGender("aucune");
                admin.setFoodType("omnivore");
                admin.setSportType("fitness");
                admin.setPaymentMethod("carte");
                admin.setCreatedAt(LocalDateTime.now());
                admin.setUpdatedAt(LocalDateTime.now());
                
                userRepository.save(admin);
                System.out.println("Utilisateur admin créé avec succès !");
            } else {
                System.out.println("L'utilisateur admin existe déjà.");
            }
        };
    }
} 