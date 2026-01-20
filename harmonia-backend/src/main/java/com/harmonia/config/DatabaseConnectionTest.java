package com.harmonia.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@Configuration
public class DatabaseConnectionTest {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseConnectionTest.class);

    @Bean
    public CommandLineRunner testDatabaseConnection(DataSource dataSource, JdbcTemplate jdbcTemplate) {
        return args -> {
            try (Connection connection = dataSource.getConnection()) {
                logger.info("Connexion à la base de données réussie !");
                logger.info("URL de la base de données : {}", connection.getMetaData().getURL());
                logger.info("Nom de la base de données : {}", connection.getCatalog());
                
                // Tester une requête simple
                String dbVersion = jdbcTemplate.queryForObject("SELECT VERSION()", String.class);
                logger.info("Version de MySQL : {}", dbVersion);
                
                // Vérifier si les tables existent
                int tableCount = jdbcTemplate.queryForObject(
                    "SELECT COUNT(*) FROM information_schema.tables WHERE table_schema = ?", 
                    Integer.class, 
                    connection.getCatalog()
                );
                logger.info("Nombre de tables dans la base de données : {}", tableCount);
                
            } catch (SQLException e) {
                logger.error("Erreur de connexion à la base de données : {}", e.getMessage());
                throw e;
            }
        };
    }
} 