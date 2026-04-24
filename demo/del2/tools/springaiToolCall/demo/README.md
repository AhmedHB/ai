# springaiToolCall

Det här projektet visar tool calling i Spring AI. Applikationen låter modellen anropa Java-baserade verktyg för att hämta superhjältedata och väderdata istället för att bara generera svar från sin egen modellkunskap.

## Det här demonstreras

- tool calling med `ChatClient` och annoterade `@Tool`-metoder
- integration mot Superhero API och OpenWeather
- exponerade REST-endpoints för superhjältesökning:
  - `GET /api/search?name=batman`
  - `GET /api/{id}`

## API

Applikationen exponerar följande endpoints:

- `GET /api/search?name=batman`
- `GET /api/{id}`

## Förutsättningar

- Java 21
- Maven
- `OPENAI_API_KEY` eller lokal Ollama
- `SUPERHERO_API_KEY`
- `WEATHERDATA_API_KEY` om väderverktyget ska användas
- vid lokal körning: `ollama pull gemma3:1b`

## Egna nycklar

Vid lokal körning kan du skapa `env/local.env.properties` med den här strukturen:

```properties
OPENAI_API_KEY=din-openai-nyckel
SUPERHERO_API_KEY=din-superhero-api-nyckel
WEATHERDATA_API_KEY=din-openweather-api-nyckel
```

`SUPERHERO_API_KEY` får du genom att registrera dig på `https://superheroapi.com`.

Vid molnkörning kan du skapa `env/cloud.env.properties` med samma struktur:

```properties
OPENAI_API_KEY=din-openai-nyckel
SUPERHERO_API_KEY=din-superhero-api-nyckel
WEATHERDATA_API_KEY=din-openweather-api-nyckel
```

`SUPERHERO_API_KEY` får du genom att registrera dig på `https://superheroapi.com`.

Filerna är git-ignorerade och ska inte committas.

## Köra projektet

```bash
mvn spring-boot:run -Plocal
```

eller

```bash
mvn spring-boot:run -Pcloud
```

Projektet innehåller även exempelkommandon i `docs/Commands.txt`.

## Så fungerar det

1. Modellen får tillgång till Java-metoder annoterade med `@Tool`.
2. Vid behov anropar modellen verktygen för att hämta extern data.
3. Resultatet används sedan för att formulera ett mer faktabaserat svar.
