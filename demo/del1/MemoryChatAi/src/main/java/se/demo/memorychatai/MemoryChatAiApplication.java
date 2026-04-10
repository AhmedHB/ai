package se.demo.memorychatai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Starts the Spring Boot application and component scanning for the chat service.
 */
@SpringBootApplication
public class MemoryChatAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(MemoryChatAiApplication.class, args);
    }

}
