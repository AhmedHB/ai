package se.demo.simplechatai.dto;

public record ChatRequest(String userMessage) {
    public ChatRequest {
        if (userMessage == null || userMessage.isBlank()) {
            throw new IllegalArgumentException("userMessage must not be blank");
        }
    }
}
