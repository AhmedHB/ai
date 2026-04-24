package com.example.demo.workflow;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EvaluationResult {
    private int score; // 0..100
    private RefinedResponse.Verdict verdict;
    private String reason;
    private String fix;
}
