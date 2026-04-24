# MemoryChatAi

Detta projekt visar hur en Spring Boot-applikation kan ge modellen konversationsminne. Tidigare meddelanden i samma konversation lagras i en vector store och kan användas som relevant kontext i efterföljande frågor.

## Det här demonstreras

- konversationsminne med vector store
- REST-endpointen `POST /api/chat`
- körning med antingen lokal Ollama eller OpenAI

## API

Applikationen exponerar `POST /api/chat`.

Exempel på request:

```json
{
  "userMessage": "Vad är vädret i Stockholm i maj?",
  "conversationId": "demo-1"
}
```

## Förutsättningar

- Java 21
- Maven
- Docker och Docker Compose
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

Detta projekt kräver att beroenden startas via Docker Compose innan applikationen körs.

Starta nödvändiga containrar från projektkatalogen:

```bash
docker-compose up -d
```

Bygg sedan projektet:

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

## Så fungerar det

1. Klienten skickar `userMessage` och `conversationId` till `POST /api/chat`.
2. `ChatController` tar emot requesten.
3. `ChatService` skapar en minnesadvisor kopplad till aktuell konversation.
4. Tidigare relevanta meddelanden hämtas från vector store och används som kontext.
5. Modellens svar returneras och samma konversation kan fortsätta med bevarad historik.
