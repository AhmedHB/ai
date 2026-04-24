package org.example.demo;

import org.example.demo.service.ScanService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(ScanService scanService) {
        return args -> {
            try {
                System.out.println("Starting Flight Ticket Scan...");

                var imageResource = new org.springframework.core.io.ClassPathResource("flight_ticket.jpg");
                var result = scanService.scanImage(imageResource);

                System.out.println("Scan Result: " + result);
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }
}
