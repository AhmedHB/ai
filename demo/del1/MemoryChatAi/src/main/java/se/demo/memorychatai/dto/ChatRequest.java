package se.demo.memorychatai.dto;

/**
 * Carries the user's message and conversation identifier for a chat request.
 */
public record ChatRequest(String userMessage, String conversationId) {
    public ChatRequest {
        if (userMessage == null || userMessage.isBlank()) {
            throw new IllegalArgumentException("userMessage must not be blank");
        }

        if (conversationId == null || conversationId.isBlank()) {
            conversationId = "default";
        }
    }
}
