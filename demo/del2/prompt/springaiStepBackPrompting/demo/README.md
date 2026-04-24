# springaiStepBackPrompting

Det här projektet visar step-back prompting i Spring AI. Idén är att först ta ett steg tillbaka, formulera den större frågan eller principen och därefter svara mer träffsäkert på den ursprungliga uppgiften.

## Det här demonstreras

- hur modellen kan resonera på en högre abstraktionsnivå först
- hur step-back prompting kan ge bättre svar på komplexa frågor
- hur tekniken implementeras i en enkel Spring Boot-demo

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

1. Prompten uppmuntrar modellen att först formulera en mer generell förståelse av problemet.
2. Därefter används den förståelsen för att svara på den ursprungliga frågan.
3. Resultatet visar skillnaden mellan direkt svar och step-back prompting.
