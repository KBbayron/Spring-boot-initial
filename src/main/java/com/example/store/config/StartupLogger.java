package com.example.store.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class StartupLogger implements CommandLineRunner {

    private final Environment env;

    // Inject the Environment to read configuration properties
    public StartupLogger(Environment env) {
        this.env = env;
    }

    @Override
    public void run(String... args) throws Exception {
        // Get the name of the application (defined in application.yml)
        String appName = env.getProperty("spring.application.name", "Unknown App");
        
        // Get the active profiles(dev, prd, qa)
        String[] activeProfiles = env.getActiveProfiles();
        String profile = (activeProfiles.length > 0) ? activeProfiles[0] : "default";

        System.out.println("\n=======================================================");
        System.out.println("STARTING: " + appName.toUpperCase());
        System.out.println("ENVIRONMENT: " + profile.toUpperCase());
        System.out.println("PORT: " + env.getProperty("server.port", "8080"));
        System.out.println("=======================================================\n");
    }
}