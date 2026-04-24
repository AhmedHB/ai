// File: src/main/java/com/example/demo/workflow/RefinedResponse.java
package com.example.demo.workflow;

import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RefinedResponse {

    public enum Verdict { PASS, NEEDS_IMPROVEMENT, NOT_SOLVABLE }

    private Verdict verdict;
    private String solution;

    @Builder.Default
    private List<ScoredAttempt> attempts = new ArrayList<>();

    public void addAttempt(ScoredAttempt attempt) {
        attempts.add(attempt);
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ScoredAttempt {
        private int attemptNo;
        private String solution;
        private int score;          // 0..100
        private Verdict verdict;    // PASS/NEEDS_IMPROVEMENT/NOT_SOLVABLE
        private String reason;      // short
        private String fix;         // one concrete fix or N/A
        private String evalRaw;     // optional: store raw evaluator response for debugging
    }
}
