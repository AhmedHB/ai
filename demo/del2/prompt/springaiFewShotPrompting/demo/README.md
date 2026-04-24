# springaiFewShotPrompting

Det här projektet visar few-shot prompting i Spring AI. Modellen får några få exempel i prompten för att förstå format, ton eller önskat beteende innan den svarar.

## Det här demonstreras

- hur exempel i prompten förbättrar modellens träffsäkerhet
- hur few-shot prompting skiljer sig från zero-shot prompting
- hur tekniken kan användas i en Spring Boot-baserad demo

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

1. Ett litet antal exempel skickas med i prompten.
2. Modellen använder exemplen för att förstå önskat format eller beteende.
3. Demot visar hur få exempel kan förbättra precisionen.
