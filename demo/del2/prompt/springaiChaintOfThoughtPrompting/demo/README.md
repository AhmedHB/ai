# springaiChaintOfThoughtPrompting

Det här projektet visar chain-of-thought-liknande prompting i Spring AI. Fokus ligger på att få modellen att bryta ner problemet i flera steg för att komma fram till ett bättre svar.

## Det här demonstreras

- hur stegvis resonemang kan förbättra problemlösning
- hur mer avancerade promptmönster kan användas i Spring AI
- hur demon körs som en kommandoradsbaserad Spring Boot-applikation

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

1. Prompten uppmanar modellen att resonera i flera steg.
2. Delstegen hjälper modellen att komma fram till ett mer robust svar.
3. Demot används för att visa stegvis problemlösning med promptar.
