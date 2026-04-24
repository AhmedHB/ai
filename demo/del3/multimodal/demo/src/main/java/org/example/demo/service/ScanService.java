// src/main/java/org/example/demo/service/ScanService.java
package org.example.demo.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.demo.model.FlightInfo;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;

import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Objects;

@Service
public class ScanService {

    private final ChatModel chatModel;
    private final ImageModel imageModel; // may be null depending on provider
    private final ObjectMapper objectMapper;

    public ScanService(ChatModel chatModel, ObjectProvider<ImageModel> imageModelProvider) {
        this.chatModel = chatModel;
        this.imageModel = imageModelProvider.getIfAvailable();

        this.objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public FlightInfo scanImage(Resource imageFile) throws JsonProcessingException {
        String extractedText = extractTicketText(imageFile);

        String json = toStrictJson(extractedText);
        FlightInfo flightInfo = objectMapper.readValue(json, FlightInfo.class);

        flightInfo.setGreetingImageUrl(generateGreetingImageSafe(flightInfo.getDestination()));

        return flightInfo;
    }

    private String extractTicketText(Resource imageFile) {
        String instruction = """
                Read the flight ticket / boarding pass image.
                Extract all available details you can see, including:
                - passenger name
                - flight number
                - origin (airport/city code)
                - destination (airport/city code)
                - date
                - time
                - seat number

                Output as plain text (not JSON). Be factual and concise.
                If something is not present, say "missing".
                """;

        MimeType mimeType = guessMimeType(imageFile);

        UserMessage userMessage = UserMessage.builder()
                .text(instruction)
                .media(new Media(mimeType, imageFile))
                .build();

        ChatResponse response = chatModel.call(
                new Prompt(userMessage,
                        ChatOptions.builder()
                                .temperature(0.0)
                                .build())
        );

        return Objects.requireNonNull(response.getResult().getOutput().getText()).trim();
    }

    private String toStrictJson(String extractedText) {
        String instruction = """
                Convert the following extracted ticket text into EXACTLY ONE JSON object.
                Output ONLY JSON. No markdown. No commentary.

                Rules:
                - Use empty string "" for missing string fields.
                - Use null for missing date/time.
                - date must be "YYYY-MM-DD" or null
                - time must be "HH:MM:SS" (24-hour) or null
                - origin/destination should be airport/city code if available, otherwise city name, otherwise "".

                JSON schema:
                {
                  "name": "",
                  "flightNumber": "",
                  "origin": "",
                  "destination": "",
                  "date": "YYYY-MM-DD or null",
                  "time": "HH:MM:SS or null",
                  "seatNumber": "",
                  "greetingImageUrl": ""
                }

                Extracted text:
                %s
                """.formatted(extractedText);

        ChatResponse response = chatModel.call(new Prompt(
                new UserMessage(instruction),
                ChatOptions.builder()
                        .temperature(0.0)
                        .build()
        ));

        String raw = Objects.requireNonNull(response.getResult().getOutput().getText()).trim();

        String json = extractFirstJsonObject(raw);
        if (json == null) {
            json = repairToJson(raw);
        }

        if (json == null) {
            throw new IllegalStateException("Model did not return JSON.\nRAW:\n" + raw);
        }

        return json;
    }

    private String repairToJson(String messyText) {
        String instruction = """
                You will be given a response that may contain non-JSON text.
                Output ONLY a valid JSON object that matches this schema, and nothing else:

                {
                  "name": "",
                  "flightNumber": "",
                  "origin": "",
                  "destination": "",
                  "date": "YYYY-MM-DD or null",
                  "time": "HH:MM:SS or null",
                  "seatNumber": "",
                  "greetingImageUrl": ""
                }

                Input:
                %s
                """.formatted(messyText);

        ChatResponse response = chatModel.call(new Prompt(
                new UserMessage(instruction),
                ChatOptions.builder().temperature(0.0).build()
        ));

        String raw = Objects.requireNonNull(response.getResult().getOutput().getText()).trim();
        return extractFirstJsonObject(raw);
    }

    private String generateGreetingImageSafe(String destination) {
        if (imageModel == null) return "";
        if (destination == null || destination.isBlank()) return "";

        String promptText = """
                Create a beautiful travel collage showing iconic attractions and scenery from %s.
                Photorealistic, vibrant, high quality.
                """.formatted(destination);

        try {
            ImageResponse response = imageModel.call(new ImagePrompt(promptText));
            var output = response.getResult().getOutput();

            String url = output.getUrl();
            if (url != null && !url.isBlank()) {
                return url.trim();
            }

            String b64 = output.getB64Json();
            if (b64 == null || b64.isBlank()) {
                System.out.println("Image output had neither url nor base64: " + output);
                return "";
            }

            byte[] imageBytes = Base64.getDecoder().decode(b64);

            Path outputDir = Path.of("generated-images");
            Files.createDirectories(outputDir);

            String safeName = destination.replaceAll("[^a-zA-Z0-9]", "_");
            Path filePath = outputDir.resolve(safeName + ".png");

            try (FileOutputStream fos = new FileOutputStream(filePath.toFile())) {
                fos.write(imageBytes);
            }

            System.out.println("Greeting image saved to: " + filePath.toAbsolutePath());
            return filePath.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private static String extractFirstJsonObject(String text) {
        if (text == null) return null;

        int start = text.indexOf('{');
        if (start < 0) return null;

        int depth = 0;
        for (int i = start; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '{') depth++;
            else if (c == '}') {
                depth--;
                if (depth == 0) {
                    return text.substring(start, i + 1);
                }
            }
        }
        return null;
    }

    private static MimeType guessMimeType(Resource imageFile) {
        String name = imageFile.getFilename();
        if (name == null) return MimeTypeUtils.IMAGE_JPEG;

        String lower = name.toLowerCase();
        if (lower.endsWith(".png")) return MimeTypeUtils.IMAGE_PNG;
        if (lower.endsWith(".webp")) return MimeTypeUtils.parseMimeType("image/webp");
        return MimeTypeUtils.IMAGE_JPEG;
    }
}
