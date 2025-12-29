package es.bcnc.commercial.pricing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class for the Pricing Service.
 * This class serves as the entry point for the Spring Boot application.
 * 
 * @SpringBootApplication enables auto-configuration, component scanning, and property support.
 */
@SpringBootApplication
public class PricesApplication {
    public static void main(String[] args) {
        SpringApplication.run(PricesApplication.class, args);
    }
}
