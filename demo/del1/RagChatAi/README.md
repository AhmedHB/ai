# RagChatAi

Detta projekt visar Retrieval-Augmented Generation i Spring Boot. Applikationen kombinerar en språkmodell med dokumentkontext från indexerad flygdata och använder den informationen för att svara på frågor om exempelvis avgångar, datum och status.

## Det här demonstreras

- RAG med dokumentbaserad sökning
- REST-endpointen `POST /api/chat`
- körning med antingen lokal Ollama eller OpenAI

## API

Applikationen exponerar `POST /api/chat`.

Exempel på request:

```json
{
  "userMessage": "Vilka flyg är försenade 2025-05-12?"
}
```

## Förutsättningar

- Java 21
- Maven
- `OPENAI_API_KEY` eller lokal Ollama
- vid lokal körning behöver Ollama finnas på `http://localhost:11434`

Projektet kan köras med profilerna `local-ollama` och `cloud-openai`.

## Egna nycklar

För profilen `local-ollama` behövs ingen `env/local.env.properties`.

För profilen `cloud-openai` kan du skapa filen `env/cloud.env.properties` med den här strukturen:

```properties
OPENAI_API_KEY=din-openai-nyckel
```

Filen är git-ignorerad och ska inte committas.

## Köra projektet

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

Vid uppstart läses dokument från klasspath-resursen som konfigureras via:

```yaml
app:
  documents:
    metadata:
      filename: flights.md
```

Dokumentraderna indexeras i en in-memory vector store och används sedan för sökning.

## Så fungerar det

1. Klienten skickar en fråga till `POST /api/chat`.
2. `ChatService` försöker först hitta exakta dokumentträffar baserat på exempelvis datum, flightnummer eller status.
3. Om ingen exakt träff hittas används semantisk sökning i vector store.
4. Hittad dokumentkontext byggs in i den prompt som skickas till modellen.
5. Modellen instrueras att svara enbart baserat på den tillgängliga kontexten.
