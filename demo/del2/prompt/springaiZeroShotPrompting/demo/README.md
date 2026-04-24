# springaiZeroShotPrompting

Det här projektet visar zero-shot prompting i Spring AI. Användaren ger modellen en uppgift utan exempel, och modellen förväntas lösa den direkt utifrån instruktionen.

## Det här demonstreras

- zero-shot prompting utan tränings- eller exempeldialog
- hur tydliga instruktioner påverkar modellens svar
- enkel körning som Spring Boot-applikation i terminalen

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

1. En uppgift skickas till modellen utan exempel i prompten.
2. Modellen svarar direkt utifrån instruktionen.
3. Resultatet används för att visa zero-shot prompting i praktiken.
