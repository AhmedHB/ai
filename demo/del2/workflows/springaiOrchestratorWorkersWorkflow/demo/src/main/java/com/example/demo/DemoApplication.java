package com.example.demo;

import com.example.demo.workflow.OrchestratorWorkersWorkflow;

import com.example.demo.workflow.WorkerResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Map;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }


    @Bean
    public CommandLineRunner commandLineRunner(ChatClient.Builder builder) {
        return args -> {
            ChatClient chatClient = builder.build();

            System.out.println("Orchestrator Workers Workflow:");
            orchestrate(chatClient);
        };
    }

    private void orchestrate(ChatClient chatClient) throws JsonProcessingException {
        OrchestratorWorkersWorkflow workflow = new OrchestratorWorkersWorkflow(chatClient);
        WorkerResponse response = workflow.process(
                "Generate both technical and user-friendly documentation for a REST API endpoint"
        );

        System.out.println("Analysis: " + response.getAnalysis());
        System.out.println("Worker Outputs: " + response.getWorkerResponses());
    }
}
