package com.example.store.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConnectionChecker implements CommandLineRunner {
    // Inject JdbcTemplate to check database connectivity
    private final JdbcTemplate jdbcTemplate;
    // Constructor injection of JdbcTemplate to check database connectivity
    public DatabaseConnectionChecker(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    // Creates the run method
    @Override
    public void run(String... args) throws Exception {
        try {
            jdbcTemplate.execute("SELECT 1");
            System.out.println("===============================================");
            System.out.println("DATABASE CONNECTION SUCCESSFULLY ESTABLISHED");
            System.out.println("DATABASE NAME: " + jdbcTemplate.getDataSource().getConnection().getCatalog());
            System.out.println("===============================================");
        } catch (Exception e) {
            System.err.println("===============================================");
            System.err.println("CRITICAL ERROR: COULD NOT CONNECT TO THE DATABASE");
            System.err.println("Detail: " + e.getMessage());
            System.err.println("===============================================");

        }
    }
}