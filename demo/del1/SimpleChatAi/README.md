# SimpleChatAi

Detta projekt visar den enklaste formen av en Spring Boot-applikation med Spring AI. Fokus ligger på att skicka en användarfråga till en språkmodell och returnera modellens svar utan extra promptstyrning, minne eller dokumentkontext.

## Funktion

Applikationen exponerar ett REST-API:

- `POST /api/chat`

Exempel på request:

```json
{
  "userMessage": "Hej, vad kan du hjälpa mig med?"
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

1. Klienten skickar `userMessage` till `POST /api/chat`.
2. `ChatController` tar emot requesten.
3. `ChatService` skickar meddelandet vidare till den konfigurerade modellen via Spring AI `ChatClient`.
4. Modellens svar returneras som ren text.

## Syfte i del 1

Detta exempel är tänkt som startpunkt för genomgången. Det visar den minsta fungerande integrationen mellan Spring Boot och generativ AI innan mer avancerade mönster som promptstyrning, minne och RAG introduceras.
