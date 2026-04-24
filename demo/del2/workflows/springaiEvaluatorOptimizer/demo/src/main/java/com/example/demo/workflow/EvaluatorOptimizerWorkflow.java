// File: src/main/java/com/example/demo/workflow/EvaluatorOptimizerWorkflow.java
package com.example.demo.workflow;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.client.ChatClient;

import java.util.Objects;

public class EvaluatorOptimizerWorkflow {

    private final ChatClient chatClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public EvaluatorOptimizerWorkflow(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    /**
     * Generates multiple candidate solutions, scores each, returns best.
     * Stores raw evaluator JSON into ScoredAttempt.evalRaw.
     */
    public RefinedResponse loopWithScores(String task, int maxAttempts, int earlyStopScore) {
        RefinedResponse response = new RefinedResponse();

        RefinedResponse.ScoredAttempt best = null;
        String previousBestSolution = null;
        String previousBestFix = null;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {

            String solverPrompt = buildSolverPrompt(task, attempt, previousBestSolution, previousBestFix);

            // Ensure solver returns RAW Java (no markdown fences)
            String solution = Objects.requireNonNull(chatClient.prompt(solverPrompt)
                            .call()
                            .content())
                    .trim();

            EvaluationWrapper wrapper = evaluateWithRaw(solution, task);
            EvaluationResult eval = wrapper.result;

            RefinedResponse.ScoredAttempt scored = RefinedResponse.ScoredAttempt.builder()
                    .attemptNo(attempt)
                    .solution(solution)
                    .score(eval.getScore())
                    .verdict(eval.getVerdict())
                    .reason(eval.getReason())
                    .fix(eval.getFix())
                    .evalRaw(wrapper.rawJson) // <-- store raw evaluator JSON here
                    .build();

            response.addAttempt(scored);

            if (best == null || scored.getScore() > best.getScore()) {
                best = scored;
                previousBestSolution = scored.getSolution();
                previousBestFix = scored.getFix();
            }

            if (best.getVerdict() == RefinedResponse.Verdict.PASS && best.getScore() >= earlyStopScore) {
                break;
            }
        }

        if (best == null) {
            response.setVerdict(RefinedResponse.Verdict.NOT_SOLVABLE);
            return response;
        }

        response.setVerdict(best.getVerdict());
        response.setSolution(best.getSolution());

        return response;
    }

    private String buildSolverPrompt(String task, int attempt, String previousBestSolution, String previousBestFix) {
        StringBuilder sb = new StringBuilder();
        sb.append("You are an junior Java developer.\n");
        sb.append("Task: ").append(task).append("\n\n");

        sb.append("Return ONLY raw Java code.\n");
        sb.append("Do NOT include markdown.\n");
        sb.append("Do NOT include triple backticks.\n");
        sb.append("Do NOT include explanations.\n\n");

        sb.append("Keep it minimal and directly aligned to the task.\n");
        sb.append("Do NOT add unrelated patterns (no singleton, no extra methods unless asked).\n");
        sb.append("Do NOT invent constraints (e.g., non-negative) unless explicitly required.\n\n");


        if (previousBestSolution == null) {
            sb.append("Attempt ").append(attempt).append(": Provide the best possible first solution.\n");
        } else {
            sb.append("Attempt ").append(attempt).append(": Improve the previous best solution.\n");
            sb.append("Apply this FIX if relevant: ").append(previousBestFix == null ? "N/A" : previousBestFix).append("\n\n");
            sb.append("Previous best solution:\n").append(previousBestSolution).append("\n\n");
        }

        return sb.toString();
    }

    /**
     * Wrapper to keep BOTH parsed evaluation and raw JSON (for evalRaw).
     */
    private static final class EvaluationWrapper {
        private final EvaluationResult result;
        private final String rawJson;

        private EvaluationWrapper(EvaluationResult result, String rawJson) {
            this.result = result;
            this.rawJson = rawJson;
        }
    }

    /**
     * Generic evaluator for any Java task.
     * Returns both parsed EvaluationResult and raw JSON.
     */
    /*private EvaluationWrapper evaluateWithRaw(String solution, String task) {
        String prompt =
                "You are a strict senior Java code reviewer.\n" +
                        "Evaluate the candidate solution for the given task.\n\n" +

                        "Task:\n" + task + "\n\n" +
                        "Candidate solution:\n" + solution + "\n\n" +

                        "Evaluate using these dimensions (0-100 total):\n" +
                        "1) Functional correctness (0-40)\n" +
                        "2) Code quality & best practices (0-25)\n" +
                        "3) Robustness & edge cases (0-20)\n" +
                        "4) Compilation validity (0-15)\n\n" +

                        "Verdict rules:\n" +
                        "- PASS if score >= 85 AND the solution is functionally correct.\n" +
                        "- NEEDS_IMPROVEMENT if the task is solvable but issues exist.\n" +
                        "- NOT_SOLVABLE only if the task cannot be implemented in Java.\n\n" +

                        "Return ONLY valid JSON, no markdown, no extra text, exactly:\n" +
                        "{\n" +
                        "  \"score\": <0..100 integer>,\n" +
                        "  \"verdict\": \"PASS\"|\"NEEDS_IMPROVEMENT\"|\"NOT_SOLVABLE\",\n" +
                        "  \"reason\": \"one short sentence\",\n" +
                        "  \"fix\": \"one concrete improvement or N/A\"\n" +
                        "}";

        String json = Objects.requireNonNull(chatClient.prompt(prompt)
                        .call()
                        .content())
                .trim();

        try {
            EvaluationResult parsed = objectMapper.readValue(json, EvaluationResult.class);
            return new EvaluationWrapper(parsed, json);
        } catch (Exception e) {
            EvaluationResult fallback = EvaluationResult.builder()
                    .score(0)
                    .verdict(RefinedResponse.Verdict.NEEDS_IMPROVEMENT)
                    .reason("Evaluator did not return valid JSON.")
                    .fix("Return only valid JSON with required keys.")
                    .build();
            // Keep the raw response for debugging, even if invalid JSON
            return new EvaluationWrapper(fallback, json);
        }
    }*/

    private EvaluationWrapper evaluateWithRaw(String solution, String task) {
        String prompt =
                "You are a strict senior Java reviewer.\n" +
                        "Evaluate the candidate solution AGAINST THE TASK ONLY.\n" +
                        "Do not require features the task did not ask for.\n" +
                        "Penalize unnecessary complexity and invented requirements.\n\n" +

                        "Task:\n" + task + "\n\n" +
                        "Candidate solution:\n" + solution + "\n\n" +

                        "Scoring (0-100):\n" +
                        "1) Task fit & functional correctness (0-50)\n" +
                        "   - Solves exactly what is asked, no major missing pieces.\n" +
                        "2) Simplicity & appropriateness (0-20)\n" +
                        "   - Avoids over-engineering, unnecessary patterns (e.g., singleton, extra CAS loops).\n" +
                        "3) Java best practices (0-15)\n" +
                        "   - Clean API, naming, encapsulation, idiomatic Java.\n" +
                        "4) Compilation validity (0-15)\n" +
                        "   - Would compile as shown; imports/types are correct.\n\n" +

                        "Verdict rules:\n" +
                        "- PASS if score >= 85 AND there are no major correctness issues.\n" +
                        "- NEEDS_IMPROVEMENT if solvable but issues exist.\n" +
                        "- NOT_SOLVABLE only if impossible in Java.\n\n" +

                        "Return ONLY valid JSON (no markdown, no extra text):\n" +
                        "{\n" +
                        "  \"score\": <0..100 integer>,\n" +
                        "  \"verdict\": \"PASS\"|\"NEEDS_IMPROVEMENT\"|\"NOT_SOLVABLE\",\n" +
                        "  \"reason\": \"one short sentence\",\n" +
                        "  \"fix\": \"one concrete change or N/A\"\n" +
                        "}\n\n" +
                        "Important:\n" +
                        "- If the task mentions thread-safety, verify thread-safety.\n" +
                        "- If the task does NOT mention thread-safety, do NOT score on it.\n" +
                        "- If you claim a bug, it must be real and specific.";

        String json = Objects.requireNonNull(chatClient.prompt(prompt).call().content()).trim();

        try {
            EvaluationResult parsed = objectMapper.readValue(json, EvaluationResult.class);
            return new EvaluationWrapper(parsed, json);
        } catch (Exception e) {
            EvaluationResult fallback = EvaluationResult.builder()
                    .score(0)
                    .verdict(RefinedResponse.Verdict.NEEDS_IMPROVEMENT)
                    .reason("Evaluator did not return valid JSON.")
                    .fix("Return only valid JSON with required keys.")
                    .build();
            return new EvaluationWrapper(fallback, json);
        }
    }
}
