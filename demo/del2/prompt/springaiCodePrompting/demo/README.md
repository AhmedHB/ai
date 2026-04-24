# springaiCodePrompting

Det här projektet visar code prompting i Spring AI. Syftet är att använda språkmodellen för kodrelaterade uppgifter, till exempel förklaringar, generering eller förbättring av kod.

## Det här demonstreras

- hur promptar kan utformas för kodnära problem
- hur modellens svar kan styras mot teknisk output
- hur en enkel Spring Boot-demo kan användas för experiment med kodassistans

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

1. Modellen får kodrelaterade instruktioner eller frågor.
2. Prompten styr svaret mot teknisk och utvecklarinriktad output.
3. Resultatet används för att demonstrera code prompting i Spring AI.
