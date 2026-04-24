package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {
    private static final Logger LOG =
            LoggerFactory.getLogger(DemoApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(ChatClient.Builder builder,
                                    ChatModel chatModel) {
        return args -> {
            ChatClient chatClient = builder.build();
            String input = "Tell me a joke";
            makeChatClientRequest(chatClient, input);

            //makeChatModelRequest(chatModel, input);
        };
    }

    private void makeChatClientRequest(ChatClient chatClient, String input){
        LOG.info("Input: {}", input);

        String response = chatClient
                .prompt()
                .user(input)
                .call()
                .content();

        LOG.info("Answer: {}", response);
    }

    private void makeChatModelRequest(ChatModel chatModel,  String input){
        LOG.info("Input: {}", input);

        String response = chatModel.call(new Prompt(input))
                .getResult().getOutput().getText();

        LOG.info("Answer: {}", response);
    }
}
