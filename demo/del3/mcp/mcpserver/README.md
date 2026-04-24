# mcpserver

Det här projektet är en MCP-server byggd med Spring AI. Servern exponerar verktyg för att söka efter superhjältar och hämta detaljerad information, både som MCP-verktyg och via vanliga REST-endpoints.

## Det här demonstreras

- hur en MCP-server sätts upp i Spring Boot
- verktyg registrerade med `@Tool` för superhjältesökning
- SSE-endpoint för MCP på `/sse`
- REST-endpoints:
  - `GET /api/search?name=batman`
  - `GET /api/{id}`

## API

Applikationen exponerar följande gränssnitt:

- MCP via `/sse`
- `GET /api/search?name=batman`
- `GET /api/{id}`

## Förutsättningar

- Java 21
- Maven
- `SUPERHERO_API_KEY`

## Egna nycklar

Vid lokal körning kan du skapa `env/local.env.properties` med den här strukturen:

```properties
SUPERHERO_API_KEY=din-superhero-api-nyckel
```

`SUPERHERO_API_KEY` får du genom att registrera dig på `https://superheroapi.com`.

Vid molnkörning kan du skapa `env/cloud.env.properties` med samma struktur:

```properties
SUPERHERO_API_KEY=din-superhero-api-nyckel
```

`SUPERHERO_API_KEY` får du genom att registrera dig på `https://superheroapi.com`.

Filerna är git-ignorerade och ska inte committas.

## Köra projektet

```bash
mvn spring-boot:run
```

Servern startar på port `9090`.

## Så fungerar det

1. Servern registrerar verktyg via `@Tool`.
2. Verktygen exponeras över MCP med SSE som transport.
3. Samma superhjältefunktioner finns även tillgängliga via REST.
