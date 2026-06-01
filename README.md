# AI-Powered Incident Root Cause Analyzer

An intelligent backend platform that helps engineering and operations teams rapidly identify, analyze, and summarize production incidents using agentic AI workflows.

Built for the **Mphasis Hackathon** — designed solo as a first exploration into agentic AI and LLM orchestration.

---

## What it does

Modern distributed systems generate massive volumes of logs, alerts, and metrics. During production incidents, finding the actual root cause is slow and expensive.

This platform automates that process by:

- **Ingesting** logs and incident data via a Spring Boot REST API
- **Retrieving context** using RAG (Retrieval-Augmented Generation) — grounding LLM responses in actual log/metric data rather than hallucinating
- **Analyzing root causes** through a multi-agent workflow where specialized agents handle log analysis, anomaly detection, and reasoning
- **Generating summaries** — concise, human-readable incident reports with recommended remediation actions

---

## Architecture

The system is split into two layers:

### Java layer (Spring Boot)
- Exposes REST APIs for incident ingestion and result retrieval
- Orchestrates calls to the AI layer
- Handles request routing, response parsing, and structured output

### AI layer (Python — LangChain / LangGraph)
- Multi-agent graph built with **LangGraph** — stateful agents with conditional edges and defined handoffs
- **RAG pipeline** using LangChain retrievers and a vector store for context-aware analysis
- **LLM integration** via OpenAI for root cause reasoning and incident summarization
- Custom LangChain Tools for log search and alert lookup

> The repo also includes a **Spring AI variant** that brings LLM orchestration, RAG, and prompt templating directly into the Java layer — reducing Python dependency entirely.

---

## Tech stack

| Layer | Technology |
|---|---|
| Backend API | Java, Spring Boot, Microservices |
| AI Orchestration | Python, LangChain, LangGraph |
| Spring AI variant | Spring AI, Java |
| RAG / Vector Store | ChromaDB / FAISS + embeddings |
| LLM Provider | OpenAI |
| API | REST (Swagger / Postman) |

---

## Key concepts implemented

- **Multi-agent collaboration** — separate agents for log analysis, anomaly detection, and summary generation with defined handoffs via LangGraph
- **RAG-powered context retrieval** — LLM responses grounded in actual ingested log data, not hallucinated
- **Tool use / function calling** — agents use custom LangChain Tools to query log sources programmatically
- **Structured output parsing** — LLM responses parsed into structured incident reports
- **Polyglot architecture** — Java Spring Boot orchestrating a Python AI backend via REST

---

## Running the project

```bash
# Java layer
cd ai-powered-incident-rca/spring-boot-service
./mvnw spring-boot:run

# Python AI layer
cd ai-powered-incident-rca/python-agent
pip install -r requirements.txt
python main.py
```

Set your OpenAI API key in `application.properties` or as an environment variable:
```
OPENAI_API_KEY=your_key_here
```

---

## What I learned

This was my first hands-on project with agentic AI, LangGraph, RAG pipelines, and Spring AI — built from scratch under hackathon time constraints. Key takeaways:

- LangGraph's stateful multi-agent graphs are powerful but require careful state schema design
- Spring AI significantly simplifies LLM integration for Java engineers compared to raw API calls
- RAG quality is highly dependent on chunking strategy and embedding model choice
- Multi-agent systems need clear handoff contracts — ambiguous agent boundaries cause reasoning loops

---

## Author

**Ambati Saikrishna Teja**
Senior Backend Engineer · Samsung R&D Institute Bengaluru · IIT Kharagpur

[LinkedIn](https://www.linkedin.com/in/saikrishna-teja) 
