package com.phonepe.phonepay_wallet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PhonePeWalletApplication {

    public static void main(String[] args) {
        SpringApplication.run(PhonePeWalletApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("PhonePe Wallet Backend Started!");
        System.out.println("API Base URL: http://localhost:9090/api");
        System.out.println("Swagger UI: http://localhost:9090/swagger-ui.html");
        System.out.println("API Docs: http://localhost:9090/v3/api-docs");
        System.out.println("Database: MySQL (phonepay_db)");
        System.out.println("========================================\n");
    }
}
