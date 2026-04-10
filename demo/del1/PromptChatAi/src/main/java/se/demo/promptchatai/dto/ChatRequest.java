package se.demo.promptchatai.dto;

public record ChatRequest(String userMessage, String systemPrompt) {
    public ChatRequest {
        if (userMessage == null || userMessage.isBlank()) {
            throw new IllegalArgumentException("userMessage must not be blank");
        }
    }
}
