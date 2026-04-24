# Spring Boot och Generativ AI

Det här repositoryt innehåller presentationsmaterial och demoapplikationer som visar hur Spring Boot kan användas tillsammans med generativ AI och Spring AI. Materialet är upplagt som en stegvis genomgång där varje del bygger vidare på föregående nivå.

## Helhet

Projektet är uppdelat i tre delar:

- `demo/del1` introducerar grundläggande AI-integration i Spring Boot
- `demo/del2` visar prompting, tool calling och agentiska workflows
- `demo/del3` visar mer avancerade teman som MCP, multimodalitet och monitorering

Varje Spring Boot-applikation har en egen `README.md` som beskriver just det projektet, dess syfte, förutsättningar och hur det körs.

## Struktur

### Del 1: Grundläggande integration

`del1` fokuserar på de första byggblocken för att använda språkmodeller i en Spring Boot-applikation:

- `SimpleChatAi` visar en enkel chattintegration
- `PromptChatAi` visar hur systemprompt och promptstyrning används
- `MemoryChatAi` visar konversationsminne med vector store
- `RagChatAi` visar Retrieval-Augmented Generation med dokumentkontext

### Del 2: Prompting, verktyg och workflows

`del2` är uppdelad i tre teman:

- `prompt`
  - exempel på promptingmönster som zero-shot, few-shot, role prompting, step-back, chain-of-thought, self-consistency och tree of thoughts
- `tools`
  - `springaiToolCall` visar hur modellen kan anropa Java-baserade verktyg och externa API:er
- `workflows`
  - exempel på agentiska arbetsflöden som chain, routing, parallelization, evaluator-optimizer och orchestrator-workers

### Del 3: Avancerade scenarier

`del3` visar mer avancerade användningsfall:

- `mcp`
  - `mcpserver` och `mcpclient` visar Model Context Protocol i Spring AI
- `multimodal`
  - visar hur bild och text kan kombineras i samma AI-flöde
- `monitorering`
  - visar observability, metrics, actuator och Prometheus för AI-anrop

## Gemensamma förutsättningar

De flesta projekten använder:

- Java 21
- Maven
- Spring Boot
- Spring AI

Vissa projekt körs mot lokal Ollama och andra kan köras mot OpenAI eller andra externa tjänster beroende på profil och konfiguration.

## Egna nycklar

Varje appkatalog innehåller en `env`-katalog. Läsaren behöver själv skapa en egen fil `env/cloud.env.properties` i respektive projekt och lägga in sina egna API-nycklar där. Filen är git-ignorerad i appkatalogerna och ska inte committas.

Exempel på nycklar som kan behövas beroende på demo:

- `OPENAI_API_KEY`
- `SUPERHERO_API_KEY`
- `WEATHERDATA_API_KEY`

## Hur materialet används

Det här repositoryt är tänkt att användas som:

- underlag för presentation och utbildning
- demonstrationsmiljö för Spring AI i praktiken
- referens för olika integrationsmönster i Spring Boot

Ett bra sätt att arbeta sig igenom materialet är:

1. börja i `demo/del1`
2. fortsätt till `demo/del2` för prompting, tools och workflows
3. avsluta med `demo/del3` för mer avancerade integrationsmönster

## Navigering

För att förstå ett enskilt projekt, gå direkt till projektets egen `README.md`. Där finns:

- vad projektet demonstrerar
- om det exponerar API eller körs som CLI-demo
- vilka nycklar och beroenden som krävs
- exakt hur projektet startas
