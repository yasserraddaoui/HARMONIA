package com.harmonia.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.harmonia.repository")
@EnableTransactionManagement
public class DatabaseConfig {
    // Cette classe est vide car la configuration de base est suffisante
    // Vous pouvez ajouter des configurations supplémentaires ici si nécessaire
} 