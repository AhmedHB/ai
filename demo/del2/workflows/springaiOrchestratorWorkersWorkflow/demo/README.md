# springaiOrchestratorWorkersWorkflow

Det här projektet visar ett orchestrator-workers-mönster i Spring AI. En orchestrator analyserar en uppgift och låter sedan en eller flera specialiserade workers utföra delar av arbetet.

## Det här demonstreras

- hur en överordnad agent kan delegera arbete till specialiserade workers
- hur teknisk och användarvänlig dokumentation kan produceras parallellt eller selektivt
- hur agentflöden kan byggas upp i en Spring Boot-applikation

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

1. En orchestrator analyserar användarens uppgift.
2. En eller flera workers väljs ut beroende på behov.
3. Worker-resultat kombineras till ett slutligt svar.
