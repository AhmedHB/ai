package com.example.demo;

import com.example.demo.workflow.ParallelizationWorkflow;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
    @Bean
    public CommandLineRunner commandLineRunner(ChatClient.Builder builder) {
        return args -> {
            ChatClient chatClient = builder.build();

            System.out.println("Parallelization Workflow:");
            List<String> parallelResponse = parallel(chatClient);
            parallelResponse.forEach(System.out::println);
        };
    }

    private List<String> parallel(ChatClient chatClient) {
        return new ParallelizationWorkflow(chatClient)
                .parallel(
                        "Analyze how market changes will impact %s stakeholder group.",
                        List.of(
                                "Customers",
                                "Employees",
                                "Investors",
                                "Suppliers"
                        )
                );
    }
}
