package com.example.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Arrays;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Bean
    public CommandLineRunner runner(ChatClient.Builder builder) {
        return args -> {
            ChatClient chatClient = builder.build();
            contextualPrompting(chatClient);
        };
    }

    /**
     * When adaptiong response to a domain knowledge
     * @param chatClient
     */
    private void contextualPrompting(ChatClient chatClient) {
        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(0.0)
                .build();

        String articleSuggestions = chatClient
                .prompt()
                .user(u ->
                        u.text("""
                            Suggest 3 topics to write an article about with a few lines of
                            description of what this article should contain.
        
                            Context: {context}
                        """)
                        .param("context", "You are writing for a blog about retro 80's arcade video games.")
                )
                .options(chatOptions)
                .call()
                .content();
        System.out.println("Output: " + articleSuggestions);
    }
}
