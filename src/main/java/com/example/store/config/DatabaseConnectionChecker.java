package com.example.store.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConnectionChecker implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseConnectionChecker(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) throws Exception {
        try {
            jdbcTemplate.execute("SELECT 1");
            System.out.println("===============================================");
            System.out.println("DATABASE CONNECTION SUCCESSFULLY ESTABLISHED");
            System.out.println("===============================================");
        } catch (Exception e) {
            System.err.println("===============================================");
            System.err.println("CRITICAL ERROR: COULD NOT CONNECT TO THE DATABASE");
            System.err.println("Detail: " + e.getMessage());
            System.err.println("===============================================");

        }
    }
}