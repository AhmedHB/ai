package com.example.demo;

import com.example.demo.workflow.EvaluatorOptimizerWorkflow;

import com.example.demo.workflow.RefinedResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Comparator;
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

            System.out.println("Evaluator Optimizer Workflow:");
            evaluatorOptimizer(chatClient);
        };
    }

    private void evaluatorOptimizer(ChatClient chatClient) {
        EvaluatorOptimizerWorkflow workflow = new EvaluatorOptimizerWorkflow(chatClient);

        RefinedResponse response = workflow.loopWithScores(
                "Create a Java class implementing a thread-safe counter using best practices",
                10,   // maxAttempts
                90   // earlyStopScore
        );

        System.out.println("Best Verdict: " + response.getVerdict());
        System.out.println("Best Solution:\n" + response.getSolution());

        System.out.println("\n========== Leaderboard ==========");

        response.getAttempts().stream()
                .sorted(Comparator.comparingInt(RefinedResponse.ScoredAttempt::getScore).reversed())
                .forEach(a -> {
                    System.out.println("--------------------------------------------");
                    System.out.printf("Attempt #%d%n", a.getAttemptNo());
                    System.out.printf("Score   : %d%n", a.getScore());
                    System.out.printf("Verdict : %s%n", a.getVerdict());
                    System.out.printf("Reason  : %s%n", a.getReason());
                    System.out.printf("Fix     : %s%n", a.getFix());
                    System.out.println("\nSolution:");
                    System.out.println(a.getSolution());
                    System.out.println("--------------------------------------------\n");
                });
    }
}
