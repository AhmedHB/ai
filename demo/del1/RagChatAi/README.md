# RagChatAi

Detta projekt visar Retrieval-Augmented Generation i Spring Boot. Applikationen kombinerar en språkmodell med dokumentkontext från indexerad flygdata och använder den informationen för att svara på frågor om exempelvis avgångar, datum och status.

## Funktion

Applikationen exponerar ett REST-API:

- `POST /api/chat`

Exempel på request:

```json
{
  "userMessage": "Vilka flyg är försenade 2025-05-12?"
}
```

## Teknik

- Java 21
- Spring Boot
- Spring AI
- Maven
- Spring Security
- Embeddings och vector store för dokumentbaserad sökning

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

Vid uppstart läses dokument från klasspath-resursen som konfigureras via:

```yaml
app:
  documents:
    metadata:
      filename: flights.md
```

Dokumentraderna indexeras i en in-memory vector store och används sedan för sökning.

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

1. Klienten skickar en fråga till `POST /api/chat`.
2. `ChatService` försöker först hitta exakta dokumentträffar baserat på exempelvis datum, flightnummer eller status.
3. Om ingen exakt träff hittas används semantisk sökning i vector store.
4. Hittad dokumentkontext byggs in i den prompt som skickas till modellen.
5. Modellen instrueras att svara enbart baserat på den tillgängliga kontexten.

## Syfte i del 1

Detta exempel visar hur RAG kan användas i Spring Boot för att minska hallucinationer och förankra modellens svar i konkret data. Det kompletterar de tidigare exemplen genom att introducera dokumentbaserad hämtning som en del av promptflödet.
