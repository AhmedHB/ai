# springaiSelfConsistencyPrompting

Det här projektet visar self-consistency prompting i Spring AI. Modellen kan generera flera resonemang eller svarsalternativ och välja det mest konsekventa resultatet.

## Det här demonstreras

- hur flera svarsspår kan användas för högre kvalitet
- hur self-consistency kan minska slumpmässiga eller svaga svar
- hur mönstret används i en enkel Spring Boot-demo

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

1. Modellen genererar flera möjliga svar eller resonemang.
2. Ett mer konsekvent resultat väljs ut eller sammanställs.
3. Demot visar hur self-consistency kan förbättra slutsvaret.
