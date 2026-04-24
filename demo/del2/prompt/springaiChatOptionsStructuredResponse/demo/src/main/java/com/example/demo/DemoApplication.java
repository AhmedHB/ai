package com.example.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.annotation.Value;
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
    public CommandLineRunner runner(ChatClient.Builder builder) {
        return args -> {
            ChatClient chatClient = builder.build();
            outputFormat(chatClient);
        };
    }

    private void outputFormat(ChatClient chatClient) {
        ActorFilms actorFilms = chatClient
                //.prompt("Generate the filmography for a random actor.")
                .prompt("""
                        Return ONLY valid JSON.
                        
                        JSON schema:
                        {
                          "actor": "string",
                          "movies": ["string", "string", "..."]
                        }
                        
                        Pick a random actor and list 8-15 movies.
                        """)
                .call()
                .entity(ActorFilms.class);
        System.out.println("Output : " + actorFilms);
    }
}
