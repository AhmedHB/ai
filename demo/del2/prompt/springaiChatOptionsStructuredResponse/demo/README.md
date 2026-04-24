# springaiChatOptionsStructuredResponse

Det här projektet visar hur Spring AI kan användas för att få strukturerade svar från modellen, samtidigt som `chat options` används för att styra svarens form och omfattning.

## Det här demonstreras

- hur modellen kan returnera data i ett mer förutsägbart format
- hur temperatur och token-gränser påverkar strukturerade svar
- hur en Spring Boot-demo kan användas för att prova strukturerad output

## API

Projektet exponerar inget REST-API. Det körs som en kommandoradsapplikation via Spring Boot.

## Förutsättningar

- Java 21
- Maven
- `OPENAI_API_KEY` eller lokal Ollama
- vid lokal körning: `ollama pull gemma3:1b`

## Egna nycklar

Vid lokal körning kan du skapa `env/local.env.properties` med den här strukturen:

```properties
OPENAI_API_KEY=din-openai-nyckel
APP_USE_CLOUD=false
```

Vid molnkörning kan du skapa `env/cloud.env.properties` med:

```properties
OPENAI_API_KEY=din-openai-nyckel
APP_USE_CLOUD=true
```

Filerna är git-ignorerade och ska inte committas.

## Köra projektet

```bash
mvn spring-boot:run -Plocal
```

eller

```bash
mvn spring-boot:run -Pcloud
```

## Så fungerar det

1. Modellen instrueras att svara i ett strukturerat format.
2. Chat options används för att begränsa variation och storlek på svaret.
3. Demot visar hur mer förutsägbar output kan uppnås.
