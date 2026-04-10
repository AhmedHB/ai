package se.demo.promptchatai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Startklass för PromptChatAi och bootstrappar Spring Boot-applikationen.
 */
@SpringBootApplication
public class PromptChatAiApplication {
    private static final Logger LOG =
            LoggerFactory.getLogger(PromptChatAiApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(PromptChatAiApplication.class, args);
        LOG.info("Application started");
    }

}
