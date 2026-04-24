# springaiChainWorkflow

Det här projektet visar ett kedjat workflow i Spring AI där resultatet från ett steg skickas vidare som indata till nästa steg.

## Det här demonstreras

- hur flera promptsteg kan kopplas ihop i sekvens
- hur output från ett steg blir input till nästa
- hur man bygger ett enkelt pipeline-flöde i Spring Boot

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
```

Vid molnkörning kan du skapa `env/cloud.env.properties` med samma struktur:

```properties
OPENAI_API_KEY=din-openai-nyckel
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

1. Ett första steg producerar output från en prompt.
2. Output skickas vidare till nästa steg i kedjan.
3. Flera steg bygger successivt upp ett slutresultat.
