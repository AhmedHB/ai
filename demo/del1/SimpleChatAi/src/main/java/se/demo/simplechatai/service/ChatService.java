package se.demo.simplechatai.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import se.demo.simplechatai.dto.ChatRequest;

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
     * Bearbetar en chattförfrågan genom att skapa en klient vid behov, skicka
     * användarens meddelande till AI-modellen och returnera modellens svar som text.
     * Returnerar null om ingen klient finns konfigurerad, om svaret är tomt
     * eller om ett fel uppstår under anropet.
     */
    public String processChatRequest(ChatRequest requestDTO) {
        ChatClient.Builder builder = chatClientBuilderProvider.getIfAvailable();
        if (builder == null) {
            return null;
        }

        try {
            ChatOptions chatOptions = ChatOptions.builder()
                    .build();

            String content = builder.build()
                    .prompt()
                    .options(chatOptions)
                    .user(requestDTO.userMessage())
                    .call()
                    .content();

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
