# springaiSystemPrompting

Det här projektet visar system prompting i Spring AI. Tyngdpunkten ligger på hur systeminstruktioner sätter ramar för modellens beteende, ton och regler innan användarfrågan behandlas.

## Det här demonstreras

- hur systemprompten styr modellen globalt
- hur tydliga regler kan ge mer konsekventa svar
- hur Spring Boot används för att köra promptdemot lokalt eller i molnet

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

1. En systemprompt definierar modellens regler och beteende.
2. Användarfrågan tolkas inom ramen för dessa instruktioner.
3. Demot visar hur systemnivån påverkar svarens kvalitet och konsistens.
