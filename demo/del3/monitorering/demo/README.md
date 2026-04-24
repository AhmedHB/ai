# monitorering demo

Det här projektet visar monitorering och observability för Spring AI. Applikationen gör ett modellanrop och exponerar sedan metrics, tracing och actuator-endpoints för att visa hur AI-anrop kan följas upp i drift.

## Det här demonstreras

- loggning av observationer via en egen `LoggingObservationHandler`
- metrics för Spring AI och generativa AI-anrop
- actuator och Prometheus-export på separat management-port

## API

Applikationen exponerar följande gränssnitt:

- applikationen på port `8080`
- actuator på port `8081`
- exempel på endpoints:
  - `/actuator`
  - `/actuator/health`
  - `/actuator/metrics`
  - `/actuator/prometheus`

## Förutsättningar

- Java 21
- Maven
- `OPENAI_API_KEY` eller lokal Ollama
- vid lokal körning: `ollama pull qwen2.5:7b`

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

1. Applikationen gör ett AI-anrop via `ChatClient` eller `ChatModel`.
2. Observationer och metrics samlas upp av Spring Boot Actuator och Micrometer.
3. Data exponeras via actuator-endpoints och kan även hämtas i Prometheus-format.
