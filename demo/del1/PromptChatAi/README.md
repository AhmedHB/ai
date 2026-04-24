# PromptChatAi

Detta projekt visar hur en Spring Boot-applikation kan styra modellens beteende med hjälp av en explicit prompt. Jämfört med `SimpleChatAi` kan klienten här skicka med en systemprompt som påverkar ton, roll och instruktioner för svaret.

## Det här demonstreras

- promptstyrning via `systemPrompt`
- REST-endpointen `POST /api/chat`
- körning med antingen lokal Ollama eller OpenAI

## API

Applikationen exponerar `POST /api/chat`.

Exempel på request:

```json
{
  "systemPrompt": "Du är en erfaren Java-utvecklare som svarar kortfattat.",
  "userMessage": "Förklara skillnaden mellan interface och abstract class."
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

## Så fungerar det

1. Klienten skickar `userMessage` och valfritt `systemPrompt` till `POST /api/chat`.
2. `ChatController` tar emot requesten.
3. `ChatService` bygger upp en prompt med Spring AI `ChatClient`.
4. Om `systemPrompt` innehåller text skickas den med som styrande instruktion till modellen.
5. Modellens svar returneras som ren text.
