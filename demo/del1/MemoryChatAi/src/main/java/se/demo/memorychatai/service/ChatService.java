package se.demo.memorychatai.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.VectorStoreChatMemoryAdvisor;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import se.demo.memorychatai.dto.ChatRequest;

/*
 * Ansvarar för att bygga och skicka chattförfrågningar via Spring AI samt koppla
 * varje förfrågan till konversationsminne lagrat i en VectorStore.
 *
 * Tjänsten hämtar en ChatClient.Builder från Spring-konteksten, skapar en
 * minnesadvisor för aktuell konversation och skickar användarens meddelande till
 * den konfigurerade språkmodellen. Om modellen inte är tillgänglig, om svaret är
 * tomt eller om ett fel uppstår returneras null.
 */
@Service
public class ChatService {
    private static final Logger LOG = LoggerFactory.getLogger(ChatService.class);
    private final ObjectProvider<ChatClient.Builder> chatClientBuilderProvider;
    private final VectorStore vectorStore;
    private final int memoryTopK;

    // Skapar tjänsten med beroenden för chattklient och vektorbaserat minne.
    public ChatService(
            ObjectProvider<ChatClient.Builder> chatClientBuilderProvider,
            VectorStore vectorStore,
            @Value("${app.model.chat.options.top_k:10}") int memoryTopK
    ) {
        this.chatClientBuilderProvider = chatClientBuilderProvider;
        this.vectorStore = vectorStore;
        this.memoryTopK = memoryTopK;
    }

    // Bearbetar en inkommande chattförfrågan genom att koppla den till rätt
    // konversationsminne, skicka användarens meddelande till modellen och returnera svaret.
    // Returnerar null om klient saknas, svaret är tomt eller om ett fel uppstår.
    public String processChatRequest(ChatRequest requestDTO) {
        ChatClient.Builder builder = chatClientBuilderProvider.getIfAvailable();
        if (builder == null) {
            return null;
        }

        try {
            ChatOptions chatOptions = ChatOptions.builder()
                    .build();

            var memoryAdvisor = VectorStoreChatMemoryAdvisor.builder(vectorStore)
                    .conversationId(requestDTO.conversationId())
                    .defaultTopK(memoryTopK)
                    .build();

            String content = builder.build()
                    .prompt()
                    .options(chatOptions)
                    .advisors(memoryAdvisor)
                    .advisors(advisorSpec -> advisorSpec
                            .param("chat_memory_conversation_id", requestDTO.conversationId())
                            // Anger hur många relevanta minnen som högst får hämtas för konversationen.
                            .param(VectorStoreChatMemoryAdvisor.TOP_K, memoryTopK))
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
