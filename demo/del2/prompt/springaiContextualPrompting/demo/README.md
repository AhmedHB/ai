# springaiContextualPrompting

Det här projektet visar contextual prompting i Spring AI. Fokus ligger på att ge modellen relevant kontext tillsammans med frågan för att få mer korrekta och användbara svar.

## Det här demonstreras

- hur extra kontext förbättrar svarens relevans
- hur prompten kan byggas upp med instruktioner och bakgrundsinformation
- körning som Spring Boot-demo utan separat användargränssnitt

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

1. Modellen får användarfrågan tillsammans med relevant bakgrundskontext.
2. Kontexten påverkar tolkning och precision i svaret.
3. Demot visar hur extra information kan förbättra kvaliteten.
