package com.example.demo.workflow;

import org.springframework.ai.chat.client.ChatClient;

public class ChainWorkflow {
    private final ChatClient chatClient;
    public ChainWorkflow(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String chain(String userInput, String[] systemPrompts) {
        String response = userInput;
        int i =1;
        for (String prompt : systemPrompts) {
            String currentIteration = String.format("Iteration: %s\nSystemPrompt: %s\nUserInput/Response: %s\n", i, prompt, response);
            System.out.println(currentIteration);

            String input = String.format("%s\n %s", prompt, response);
            response = chatClient
                    .prompt()
                    .system(prompt)
                    .user(input)
                    .call()
                    .content();
            i++;
        }

        return response;
    }
}
