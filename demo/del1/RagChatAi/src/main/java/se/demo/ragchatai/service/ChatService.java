package se.demo.ragchatai.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import se.demo.ragchatai.dto.ChatRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 Hämtar relevant dokumentkontext för en fråga och skickar slutlig prompt till chattmodellen.
 */
@Service
public class ChatService {
    private static final Logger LOG = LoggerFactory.getLogger(ChatService.class);
    private static final Pattern ISO_DATE_PATTERN = Pattern.compile("\\b\\d{4}-\\d{2}-\\d{2}\\b");
    private static final Pattern FLIGHT_NUMBER_PATTERN = Pattern.compile("\\b[A-Z]{2}\\d{3,4}\\b");

    private final ObjectProvider<ChatClient.Builder> chatClientBuilderProvider;
    private final VectorStore vectorStore;
    private final List<Document> flightDocuments;

    /*
     Skapar tjänsten med stöd för både vektorsökning och exakt dokumentfiltrering.
     */
    public ChatService(
            ObjectProvider<ChatClient.Builder> chatClientBuilderProvider,
            VectorStore vectorStore,
            List<Document> flightDocuments
    ) {
        this.chatClientBuilderProvider = chatClientBuilderProvider;
        this.vectorStore = vectorStore;
        this.flightDocuments = List.copyOf(flightDocuments);
    }

    /*
     Bygger modellens slutliga prompt utifrån hittad kontext och användarens fråga.
     */
    public String processChatRequest(ChatRequest requestDTO) {
        ChatClient.Builder builder = chatClientBuilderProvider.getIfAvailable();
        if (builder == null) {
            return null;
        }

        try {
            // Hämtar de dokument som är mest relevanta för användarens fråga.
            List<Document> matches = resolveContextDocuments(requestDTO.userMessage());

            String context = matches.stream()
                    .map(Document::getText)
                    .reduce((left, right) -> left + "\n\n" + right)
                    .orElse("Ingen relevant flygdata hittades.");

            String prompt = """
                    Du svarar endast baserat pa kontexten nedan.
                    Om svaret inte finns i kontexten ska du säga det tydligt.
                    Om flera flyg matchar ska du lista dem kort och konkret.

                    Kontext:
                    %s

                    Fraga:
                    %s
                    """.formatted(context, requestDTO.userMessage());

            ChatOptions chatOptions = ChatOptions.builder()
                    .build();

            String content = builder.build()
                    .prompt()
                    .options(chatOptions)
                    .user(prompt)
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

    /*
     Använder exakt metadata-matchning när frågan innehåller tydliga ledtrådar,
     annars används semantisk likhetssökning.
     */
    private List<Document> resolveContextDocuments(String userMessage) {
        List<Document> exactMatches = filterDocuments(userMessage);
        if (!exactMatches.isEmpty()) {
            return exactMatches;
        }

        return vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(userMessage)
                        .topK(6)
                        .similarityThresholdAll()
                        .build()
        );
    }

    /*
     Filtrerar dokument utifrån datum, flightnummer och status som hittas i frågan.
     */
    private List<Document> filterDocuments(String userMessage) {
        String normalizedMessage = userMessage.toLowerCase(Locale.ROOT);
        String requestedDate = extractFirstMatch(ISO_DATE_PATTERN, userMessage);
        String requestedFlightNumber = extractFirstMatch(FLIGHT_NUMBER_PATTERN, userMessage);
        String requestedStatus = extractStatus(normalizedMessage);

        if (requestedDate == null && requestedFlightNumber == null && requestedStatus == null) {
            return List.of();
        }

        List<Document> matches = new ArrayList<>();
        for (Document document : flightDocuments) {
            Map<String, Object> metadata = document.getMetadata();
            if (!matches(metadata, "departureDate", requestedDate)) {
                continue;
            }
            if (!matches(metadata, "flightNumber", requestedFlightNumber)) {
                continue;
            }
            if (!matches(metadata, "status", requestedStatus)) {
                continue;
            }
            matches.add(document);
        }

        return matches;
    }

    /*
     Jämför ett förväntat metadata-värde mot dokumentets metadata på ett null-säkert sätt.
     */
    private boolean matches(Map<String, Object> metadata, String key, String expectedValue) {
        if (expectedValue == null) {
            return true;
        }

        Object actualValue = metadata.get(key);
        return actualValue != null && expectedValue.equalsIgnoreCase(actualValue.toString());
    }

    /*
     Hämtar första träffen från ett reguljärt uttryck i en fråga.
     */
    private String extractFirstMatch(Pattern pattern, String text) {
        Matcher matcher = pattern.matcher(text);
        return matcher.find() ? matcher.group() : null;
    }

    /*
     Översätter svensk eller engelsk status i frågan till intern standardstatus.
     */
    private String extractStatus(String normalizedMessage) {
        if (normalizedMessage.contains("försen") || normalizedMessage.contains("delayed")) {
            return "Delayed";
        }
        if (normalizedMessage.contains("instäl") || normalizedMessage.contains("cancel")) {
            return "Cancelled";
        }
        if (normalizedMessage.contains("i tid") || normalizedMessage.contains("on time")) {
            return "On Time";
        }
        return null;
    }
}
