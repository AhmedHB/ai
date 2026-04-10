package se.demo.ragchatai.dto;

/*
 Representerar inkommande chattdata med ett enda användarmeddelande.
 */
public record ChatRequest(String userMessage) {
    /*
     Säkerställer att meddelandet finns innan vidare hantering sker.
     */
    public ChatRequest {
        if (userMessage == null || userMessage.isBlank()) {
            throw new IllegalArgumentException("userMessage must not be blank");
        }
    }
}
