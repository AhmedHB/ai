# springaiParallelizationWorkflow

Det här projektet visar parallellisering i Spring AI. Tanken är att dela upp arbetet i flera samtidiga steg för att minska väntetid eller behandla flera deluppgifter samtidigt.

## Det här demonstreras

- hur flera LLM-anrop kan köras parallellt
- hur svar kan samlas ihop efter samtidiga arbetssteg
- hur ett workflow i Spring Boot kan byggas för högre genomströmning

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

1. En uppgift delas upp i flera samtidiga delsteg.
2. Delstegen körs parallellt mot modellen.
3. Resultaten samlas ihop till ett gemensamt svar.
