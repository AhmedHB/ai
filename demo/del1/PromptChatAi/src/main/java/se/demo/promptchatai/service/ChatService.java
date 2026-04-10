package se.demo.promptchatai.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import se.demo.promptchatai.dto.ChatRequest;

/**
 * Tjänst som skickar användarens meddelande vidare till den konfigurerade AI-modellen
 * och returnerar modellens textsvar.
 */
@Service
public class ChatService {
    private static final Logger LOG = LoggerFactory.getLogger(ChatService.class);
    private final ObjectProvider<ChatClient.Builder> chatClientBuilderProvider;

    public ChatService(ObjectProvider<ChatClient.Builder> chatClientBuilderProvider) {
        this.chatClientBuilderProvider = chatClientBuilderProvider;
    }

    /**
     * Bygger en chattförfrågan från inkommande requestdata och anropar modellen.
     * Om en prompt finns med används den som systemprompt, annars skickas bara användarmeddelandet.
     */
    public String processChatRequest(ChatRequest requestDTO) {
        ChatClient.Builder builder = chatClientBuilderProvider.getIfAvailable();
        if (builder == null) {
            return null;
        }

        try {
            ChatOptions chatOptions = ChatOptions.builder()
                    .build();

            // Bygg upp chatförfrågan stegvis så att vi bara skickar med systemprompt när den faktiskt innehåller text.
            ChatClient.ChatClientRequestSpec requestSpec = builder.build().prompt();
            if (requestDTO.systemPrompt() != null && !requestDTO.systemPrompt().isBlank()) {
                requestSpec = requestSpec.system(requestDTO.systemPrompt());
            }

            String content = requestSpec
                    .options(chatOptions)
                    .user(requestDTO.userMessage())
                    .call()
                    .content();

            // Behandla tomma svar från modellen som att inget användbart svar kom tillbaka.
            if (content == null || content.isBlank()) {
                return null;
            }

            return content;
        } catch (Exception ex) {
            LOG.info("Error processing chat request: {}", ex.getMessage());
            return null;
        }
    }
}
