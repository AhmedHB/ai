# SimpleChatAi

Detta projekt visar den enklaste formen av en Spring Boot-applikation med Spring AI. Fokus ligger på att skicka en användarfråga till en språkmodell och returnera modellens svar utan extra promptstyrning, minne eller dokumentkontext.

## Det här demonstreras

- enkel chattintegration med Spring AI
- REST-endpointen `POST /api/chat`
- körning med antingen lokal Ollama eller OpenAI

## API

Applikationen exponerar `POST /api/chat`.

Exempel på request:

```json
{
  "userMessage": "Hej, vad kan du hjälpa mig med?"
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

1. Klienten skickar `userMessage` till `POST /api/chat`.
2. `ChatController` tar emot requesten.
3. `ChatService` skickar meddelandet vidare till den konfigurerade modellen via Spring AI `ChatClient`.
4. Modellens svar returneras som ren text.
