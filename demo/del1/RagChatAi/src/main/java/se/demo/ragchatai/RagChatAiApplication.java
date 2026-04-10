package se.demo.ragchatai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 Startar Spring-applikationen och initierar webb- och AI-delarna.
 */
@SpringBootApplication
public class RagChatAiApplication {
    private static final Logger LOG =
            LoggerFactory.getLogger(RagChatAiApplication.class);

    /*
     Startar applikationen med Spring Boots autokonfiguration.
     */
    public static void main(String[] args) {
        SpringApplication.run(RagChatAiApplication.class, args);
        LOG.info("Application started");
    }
}
