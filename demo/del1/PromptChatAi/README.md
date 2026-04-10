# PromptChatAi

Detta projekt visar hur en Spring Boot-applikation kan styra modellens beteende med hjälp av en explicit prompt. Jämfört med `SimpleChatAi` kan klienten här skicka med en systemprompt som påverkar ton, roll och instruktioner för svaret.

## Funktion

Applikationen exponerar ett REST-API:

- `POST /api/chat`

Exempel på request:

```json
{
  "systemPrompt": "Du är en erfaren Java-utvecklare som svarar kortfattat.",
  "userMessage": "Förklara skillnaden mellan interface och abstract class."
}
```

## Teknik

- Java 21
- Spring Boot
- Spring AI
- Maven
- Spring Security

## AI-provider

Projektet kan köras med två profiler:

- `local-ollama` för lokal körning mot Ollama
- `cloud-openai` för körning mot OpenAI

I grundkonfigurationen används:

- chatmodell för Ollama: `llama3.1:8b`
- chatmodell för OpenAI: `gpt-4o-mini`

## Konfiguration

Grundinställningar finns i `src/main/resources/application.yaml`.

OpenAI använder miljövariabeln `OPENAI_API_KEY`. Om du vill läsa från fil kan den ligga i:

```text
env/cloud-openai.env
```

Lokal Ollama använder `http://localhost:11434`.

## Starta applikationen

Bygg projektet:

```bash
mvn clean package
```

Kör med Ollama:

```bash
mvn spring-boot:run -Plocal-ollama
```

Kör med OpenAI:

```bash
mvn spring-boot:run -Pcloud-openai
```

Applikationen startar som standard på `http://localhost:8080`.

## Hur det fungerar

1. Klienten skickar `userMessage` och valfritt `systemPrompt` till `POST /api/chat`.
2. `ChatController` tar emot requesten.
3. `ChatService` bygger upp en prompt med Spring AI `ChatClient`.
4. Om `systemPrompt` innehåller text skickas den med som styrande instruktion till modellen.
5. Modellens svar returneras som ren text.

## Syfte i del 1

Detta exempel visar nästa steg efter en enkel chattintegration: hur prompt engineering kan användas i Spring Boot för att påverka modellens beteende utan att ändra applikationens kärnlogik.
