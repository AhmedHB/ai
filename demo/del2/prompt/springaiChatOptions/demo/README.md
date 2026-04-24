# springaiChatOptions

Det här projektet visar hur `chat options` används i Spring AI för att styra modellens beteende, till exempel temperatur, token-gränser och andra parametrar.

## Det här demonstreras

- hur modellinställningar konfigureras i `application.yml`
- skillnaden mellan lokal modell via Ollama och molnmodell via OpenAI
- hur en Spring Boot-demo kan användas för att experimentera med svarskvalitet och variation

## API

Projektet exponerar inget REST-API. Det körs som en kommandoradsapplikation via Spring Boot.

## Förutsättningar

- Java 21
- Maven
- antingen `OPENAI_API_KEY` eller Ollama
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

```bash
mvn spring-boot:run -Plocal
```

eller

```bash
mvn spring-boot:run -Pcloud
```

## Så fungerar det

1. Applikationen startar med konfigurerade chat options.
2. Modellen körs med vald profil och tillhörande parametrar.
3. Svaret påverkas av exempelvis temperatur och token-gränser.
