package se.demo.ragchatai.config;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/*
 Skapar en minnesbaserad vectorstore och läser in flygdata vid uppstart.
 */
@Configuration
public class RagConfig {

    /*
     Bygger vectorstore som används för semantisk sökning i indexerade dokument.
     */
    @Bean
    VectorStore vectorStore(EmbeddingModel embeddingModel) {
        return SimpleVectorStore.builder(embeddingModel).build();
    }

    /*
     Läser in konfigurerad flygdata och omvandlar den till dokument i minnet.
     */
    @Bean
    List<Document> flightDocuments(
            @Value("classpath:${app.documents.metadata.filename}") Resource flightsResource
    ) throws IOException {
        return loadFlightDocuments(flightsResource);
    }

    /*
     Lägger till förberedda flyg-rads dokument i vectorstore när applikationen startar.
     */
    @Bean
    ApplicationRunner flightDocumentIndexer(
            VectorStore vectorStore,
            List<Document> flightDocuments
    ) {
        return args -> vectorStore.add(flightDocuments);
    }

    /*
     Omvandlar varje rad i CSV-filen till ett dokument med text och metadata.
     */
    private List<Document> loadFlightDocuments(Resource flightsResource) throws IOException {
        String content = flightsResource.getContentAsString(StandardCharsets.UTF_8);
        List<String> lines = content.lines()
                .map(String::trim)
                .filter(line -> !line.isBlank())
                .toList();

        if (lines.size() < 2) {
            return List.of();
        }

        String header = lines.getFirst();
        List<Document> documents = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            String[] cells = line.split(",", -1);

            Map<String, Object> metadata = new LinkedHashMap<>();
            metadata.put("filename", flightsResource.getFilename());
            metadata.put("row", i);

            // Keep a fallback representation even if a row is malformed.
            String text = """
                    Flight row %d from %s:
                    Raw columns: %s
                    Raw row: %s
                    """.formatted(i, flightsResource.getFilename(), header, line);

            if (cells.length >= 10) {
                metadata.put("aircraft", cells[0]);
                metadata.put("departureDate", cells[1]);
                metadata.put("fromCity", cells[2]);
                metadata.put("toCity", cells[3]);
                metadata.put("departureAirport", cells[4]);
                metadata.put("arrivalAirport", cells[5]);
                metadata.put("flightNumber", cells[6]);
                metadata.put("departureTime", cells[7]);
                metadata.put("arrivalTime", cells[8]);
                metadata.put("status", cells[9]);

                text = """
                        Flight %s departs on %s from %s (%s) to %s (%s).
                        Aircraft: %s.
                        Departure time: %s.
                        Arrival time: %s.
                        Status: %s.
                        This flight record is for date %s and flight number %s.
                        Raw columns: %s
                        Raw row: %s
                        """.formatted(
                        cells[6],
                        cells[1],
                        cells[2],
                        cells[4],
                        cells[3],
                        cells[5],
                        cells[0],
                        cells[7],
                        cells[8],
                        cells[9],
                        cells[1],
                        cells[6],
                        header,
                        line
                );
            }

            documents.add(new Document(text, metadata));
        }

        return documents;
    }
}
