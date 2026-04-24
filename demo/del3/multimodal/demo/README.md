# multimodal demo

Det här projektet visar multimodal AI i Spring AI. Applikationen läser en bild av en flygbiljett eller boarding pass, extraherar information med en visionmodell och skapar därefter ett strukturerat `FlightInfo`-objekt. Om bildgenerering finns tillgänglig skapas även en hälsningsbild för destinationen.

## Det här demonstreras

- bildtolkning med en multimodal modell
- konvertering från fri text till strikt JSON
- valfri bildgenerering för resedestinationen
- körning via `CommandLineRunner` med en exempelbild från `src/main/resources`

## API

Projektet exponerar inget REST-API. Det körs som en kommandoradsapplikation via Spring Boot.

## Förutsättningar

- Java 21
- Maven
- `OPENAI_API_KEY` eller lokal Ollama
- vid lokal körning:
  - `ollama pull llama3.2-vision`
  - eventuellt även `ollama pull gemma3:1b` beroende på vald profil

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

Genererade bilder sparas i katalogen `generated-images` om modellen returnerar base64-bilddata.

## Så fungerar det

1. En bild av en flygbiljett läses in från klasspath.
2. En visionmodell extraherar text och omvandlar den till strukturerad JSON.
3. Resultatet mappas till `FlightInfo`, och en destinationsbild kan genereras som komplement.
