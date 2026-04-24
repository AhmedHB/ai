package org.example.mcpclient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class McpclientApplication {

    private static final Logger LOG =
            LoggerFactory.getLogger(McpclientApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(McpclientApplication.class, args);
    }

    @Bean
    public CommandLineRunner testLLM(ChatClient.Builder chatClientBuilder, ToolCallbackProvider tools,
                                     ConfigurableApplicationContext context) {

        return args -> {
            try {
                ChatClient chatClient = chatClientBuilder
                        .defaultToolCallbacks(tools)
                        .build();

                //String userInput = "Use superhero_search with phrase batman and list the results (id + name).";
                String userInput = "Search for batman and list the results (id + name).";
                LOG.info("\n>>> UserQuestion 1: " + userInput);
                LOG.info("\n>>> LLM Answer 1: " + chatClient.prompt(userInput).call().content());

                String userInput2 = "Give me info about id 69?";
                LOG.info("\n>>> UserQuestion 2: " + userInput2);
                LOG.info("\n>>> LLM Answer 2: " + chatClient.prompt(userInput2).call().content());


                context.close();
            } catch (Exception e) {
                LOG.info(e.getMessage());
            }
        };
    }
}
