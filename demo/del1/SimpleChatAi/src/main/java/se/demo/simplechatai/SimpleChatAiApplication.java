package se.demo.simplechatai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Startklass för SimpleChatAi och bootstrappar Spring Boot-applikationen.
 */
@SpringBootApplication
public class SimpleChatAiApplication {
    private static final Logger LOG =
            LoggerFactory.getLogger(SimpleChatAiApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(SimpleChatAiApplication.class, args);
        LOG.info("Application started");
    }
}
