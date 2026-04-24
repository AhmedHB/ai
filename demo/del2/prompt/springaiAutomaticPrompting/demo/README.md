# springaiAutomaticPrompting

Det här projektet visar automatisk prompting i Spring AI. Fokus ligger på hur modellen själv kan bygga upp eller förbättra promptar för att nå ett bättre svar utan att all styrning ligger direkt i användarens fråga.

## Det här demonstreras

- hur automatisk promptförbättring kan användas i en Spring Boot-applikation
- hur olika modellinställningar påverkar svaret
- hur demon körs som en enkel kommandoradsapplikation

## API

Projektet exponerar inget REST-API. Det körs som en kommandoradsapplikation via Spring Boot.

## Förutsättningar

- Java 21
- Maven
- antingen `OPENAI_API_KEY` eller en lokal Ollama-installation
- om du kör lokalt: `ollama pull gemma3:1b`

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

Lokal modell:

```bash
mvn spring-boot:run -Plocal
```

Molnmodell:

```bash
mvn spring-boot:run -Pcloud
```

## Så fungerar det

1. Applikationen startas som en Spring Boot-demo.
2. En promptstrategi för automatisk promptförbättring används i körningen.
3. Modellen genererar svar utifrån vald profil och konfiguration.
