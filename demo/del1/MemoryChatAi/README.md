# MemoryChatAi

Detta projekt visar hur en Spring Boot-applikation kan ge modellen konversationsminne. Tidigare meddelanden i samma konversation lagras i en vector store och kan användas som relevant kontext i efterföljande frågor.

## Funktion

Applikationen exponerar ett REST-API:

- `POST /api/chat`

Exempel på request:

```json
{
  "userMessage": "Vad är vädret i Stockholm i maj?",
  "conversationId": "demo-1"
}
```

## Teknik

- Java 21
- Spring Boot
- Spring AI
- Maven
- Spring Security
- Vector store för chattminne

## AI-provider

Projektet kan köras med två profiler:

- `local-ollama` för lokal körning mot Ollama
- `cloud-openai` för körning mot OpenAI

I grundkonfigurationen används:

- chatmodell för Ollama: `llama3.1:8b`
- embeddingmodell för Ollama: `nomic-embed-text`
- chatmodell för OpenAI: `gpt-4o-mini`
- embeddingmodell för OpenAI: `text-embedding-3-small`

## Konfiguration

Grundinställningar finns i `src/main/resources/application.yaml`.

OpenAI använder miljövariabeln `OPENAI_API_KEY`. Om du vill läsa från fil kan den ligga i:

```text
env/cloud-openai.env
```

För lokal körning behöver Ollama vara tillgängligt på `http://localhost:11434`.

Projektet använder också en vector store för att lagra och hämta konversationsminne. I koden kopplas minnet till `conversationId` och hämtas via `VectorStoreChatMemoryAdvisor`.

## Förutsättningar

Detta projekt förutsätter att Docker är installerat och att beroenden startas via Docker Compose innan applikationen körs.

Starta nödvändiga containrar från projektkatalogen:

```bash
docker-compose up -d
```

Detta behöver göras innan `MemoryChatAi` startas, eftersom applikationen är beroende av den infrastruktur som definieras i `docker-compose.yml`.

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

1. Klienten skickar `userMessage` och `conversationId` till `POST /api/chat`.
2. `ChatController` tar emot requesten.
3. `ChatService` skapar en minnesadvisor kopplad till aktuell konversation.
4. Tidigare relevanta meddelanden hämtas från vector store och används som kontext.
5. Modellens svar returneras och samma konversation kan fortsätta med bevarad historik.

## Syfte i del 1

Detta exempel visar hur Spring AI kan användas för att bygga mer naturliga dialoger där modellen inte bara svarar på en enskild fråga, utan också kan ta hänsyn till vad som sagts tidigare i samma konversation.
