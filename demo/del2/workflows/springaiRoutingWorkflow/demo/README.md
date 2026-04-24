# springaiRoutingWorkflow

Det här projektet visar routing i Spring AI. En första modell eller regel avgör vilken väg en fråga ska ta, till exempel vilken prompt, agent eller specialisering som ska användas.

## Det här demonstreras

- hur inkommande frågor kan klassificeras och routas
- hur olika behandlingsvägar kan användas beroende på innehåll
- hur routingmönstret kan byggas in i en Spring Boot-demo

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

1. Frågan analyseras och klassificeras.
2. En lämplig väg eller specialist väljs ut.
3. Svaret genereras med det flöde som passar frågetypen bäst.
