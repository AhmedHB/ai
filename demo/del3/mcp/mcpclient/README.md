# mcpclient

Det här projektet är en Spring AI-klient för MCP, Model Context Protocol. Klienten kopplar upp sig mot en MCP-server via SSE och kan använda serverns verktyg från en vanlig Spring Boot-applikation.

## Det här demonstreras

- hur en MCP-klient konfigureras i Spring AI
- uppkoppling mot `http://localhost:9090/sse`
- tool calling via en extern MCP-server istället för lokala verktyg

## API

Projektet exponerar inget eget REST-API. Det körs som en MCP-klient och kommunicerar med servern via SSE.

## Förutsättningar

- Java 21
- Maven
- att `mcpserver` är startad först
- `OPENAI_API_KEY` eller lokal Ollama
- vid lokal körning kan extra JVM-flagga behövas enligt `docs/Commands.txt`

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

Vid behov med native access:

```bash
mvn spring-boot:run -Plocal -Dspring-boot.run.jvmArguments="--enable-native-access=ALL-UNNAMED"
```

## Så fungerar det

1. Klienten ansluter till MCP-serverns SSE-endpoint.
2. Serverns verktyg registreras och görs tillgängliga för klienten.
3. Modellen kan sedan använda externa verktyg via MCP i stället för lokala Java-metoder.
