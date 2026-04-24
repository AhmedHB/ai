# springaiTreeOfThoughtsPrompting

Det här projektet visar Tree of Thoughts-prompting i Spring AI. Tekniken låter modellen utforska flera möjliga tankespår innan den väljer ett svar.

## Det här demonstreras

- hur flera alternativa resonemang kan utvärderas
- hur en mer utforskande promptstrategi kan användas i Spring AI
- skillnaden mellan kreativt och mer deterministiskt modellbeteende

## API

Projektet exponerar inget REST-API. Det körs som en kommandoradsapplikation via Spring Boot.

## Förutsättningar

- Java 21
- Maven
- `OPENAI_API_KEY` eller Ollama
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

1. Modellen uppmuntras att utforska flera möjliga tankespår.
2. Olika resonemang jämförs innan ett slutligt svar formuleras.
3. Demot visar ett mer utforskande sätt att arbeta med promptar.
