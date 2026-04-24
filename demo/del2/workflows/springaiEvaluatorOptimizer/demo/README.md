# springaiEvaluatorOptimizer

Det här projektet visar evaluator-optimizer-mönstret i Spring AI. En del av flödet granskar eller utvärderar ett svar, och en annan del förbättrar det tills resultatet blir bättre.

## Det här demonstreras

- iterativ förbättring av modellens svar
- hur en evaluator kan ge återkoppling till en optimizer
- hur ett mer robust agentflöde kan byggas i Spring Boot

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

Om du bara kör helt lokalt mot Ollama och projektet inte behöver några extra nycklar i ditt upplägg kan filen lämnas tom eller utelämnas, eftersom importen är markerad som optional.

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

1. Ett första svar genereras av modellen.
2. En evaluator granskar kvaliteten på svaret.
3. En optimizer förbättrar svaret utifrån återkopplingen.
