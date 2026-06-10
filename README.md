# 🧠 RAG System — Spring Boot Retrieval-Augmented Generation

> A production-ready RAG pipeline built entirely in **Java 21 + Spring Boot 3**, with semantic search powered by Qdrant and answers generated via Groq.

---

## 📌 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Setup Instructions](#setup-instructions)
- [API Reference](#api-reference)
- [Project Structure](#project-structure)
- [Sample Documents](#sample-documents)

---

## Overview

This system lets you upload documents (PDF or TXT), automatically parse and chunk them, generate vector embeddings locally, store them in a vector database, and then answer natural-language questions grounded entirely in your uploaded content — with full **source attribution** for every answer.

---

## ✨ Features

| Feature | Details |
|---|---|
| 📄 Document Ingestion | Supports PDF and TXT files |
| ✂️ Smart Chunking | Configurable chunk size with overlap |
| 🔢 Local Embeddings | Uses `nomic-embed-text` via Ollama |
| 🗄️ Vector Storage | Qdrant for fast similarity search |
| 🤖 LLM Generation | Groq API for answer generation |
| 📍 Source Attribution | Every answer includes the exact source chunks |
| ☕ Pure Java | No Python services — 100% Java & Spring Boot |

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3 |
| Build Tool | Maven |
| PDF Parsing | Apache PDFBox |
| Embeddings Model | `nomic-embed-text` |
| Embedding Runtime | Ollama |
| Vector Database | Qdrant |
| LLM Provider | Groq |
| HTTP Client | Spring WebClient |

---

## 🏗️ Architecture

The system is composed of two main flows: **Document Ingestion** and **Question Answering**.

### Document Ingestion Flow

```text
PDF / TXT
    ↓
DocumentController
    ↓
IngestionService
    ↓
DocumentParserService
    ↓
ChunkingService
    ↓
EmbeddingService
    ↓
Qdrant
```

### Question Answering Flow

```text
User Question
    ↓
RagController
    ↓
RagService
    ↓
RetrievalService
    ↓
Embed Question → Qdrant Search → Top-K Chunks
    ↓
GenerationService
    ↓
Groq API
    ↓
Answer + Sources
```

---

## ⚙️ Setup Instructions

### Prerequisites

- ✅ Java 21+
- ✅ Maven
- ✅ Docker
- ✅ Ollama

---

### Step 1 — Start Qdrant

```bash
docker run -p 6333:6333 -p 6334:6334 qdrant/qdrant
```

---

### Step 2 — Start Ollama

```bash
ollama serve
```

---

### Step 3 — Pull Embedding Model

```bash
ollama pull nomic-embed-text
```

---

### Step 4 — Set Groq API Key

**Windows (PowerShell):**
```powershell
$env:GROQ_API_KEY="YOUR_GROQ_API_KEY"
```

**Linux / macOS:**
```bash
export GROQ_API_KEY=YOUR_GROQ_API_KEY
```

---

### Step 5 — Run the Application

```bash
./mvnw spring-boot:run
```

> 🌐 Application runs at: `http://localhost:8081`

---

## 📡 API Reference

### 🟢 Health Check

```http
GET /health
```

**Response:**
```json
{
  "status": "UP"
}
```

---

### 📥 Ingest Document

```http
POST /api/documents/ingest
Content-Type: multipart/form-data
```

| Parameter | Type | Description |
|---|---|---|
| `file` | `multipart` | PDF or TXT file to ingest |

**Response:**
```json
{
  "fileName": "transformers.pdf",
  "characterCount": 1362,
  "processingTimeMs": 18293,
  "message": "Document processed successfully"
}
```

---

### 💬 Ask a Question

```http
POST /api/rag/ask
Content-Type: application/json
```

**Request Body:**
```json
{
  "question": "What is a transformer?"
}
```

**Response:**
```json
{
  "answer": "A transformer is a family of artificial neural network architectures based on the multi-head attention mechanism.",
  "sources": [
    {
      "fileName": "test1.pdf",
      "chunkIndex": 0,
      "text": "In deep learning, the transformer is a family of artificial neural network architectures..."
    }
  ]
}
```

---

## 📁 Project Structure

```
rag-assignment/
│
├── src/
│   ├── main/
│   │   └── java/com/sobhy/rag_assignment/
│   │       │
│   │       ├── config/
│   │       │   ├── ChunkingProperties.java
│   │       │   ├── EmbeddingProperties.java
│   │       │   ├── GroqProperties.java
│   │       │   ├── QdrantProperties.java
│   │       │   └── WebClientConfig.java
│   │       │
│   │       ├── controller/
│   │       │   ├── DocumentController.java
│   │       │   ├── HealthController.java
│   │       │   └── RagController.java
│   │       │
│   │       ├── exception/
│   │       │   ├── DocumentParsingException.java
│   │       │   ├── GlobalExceptionHandler.java
│   │       │   └── UnsupportedFileTypeException.java
│   │       │
│   │       ├── model/
│   │       │   ├── AskRequest.java
│   │       │   ├── AskResponse.java
│   │       │   ├── DocumentChunk.java
│   │       │   ├── EmbeddingRequest.java
│   │       │   ├── EmbeddingResponse.java
│   │       │   ├── ErrorResponse.java
│   │       │   ├── IngestResponse.java
│   │       │   └── SourceDto.java
│   │       │
│   │       ├── service/
│   │       │   ├── ChunkingService.java
│   │       │   ├── DocumentParserService.java
│   │       │   ├── EmbeddingService.java
│   │       │   ├── GenerationService.java
│   │       │   ├── IngestionService.java
│   │       │   ├── QdrantService.java
│   │       │   ├── RagService.java
│   │       │   └── RetrievalService.java
│   │       │
│   │       ├── util/
│   │       │   └── PromptBuilder.java
│   │       │
│   │       └── RagAssignmentApplication.java
│   │
│   ├── resources/
│   │   ├── static/
│   │   ├── templates/
│   │   └── application.properties
│   │
│   └── test/
│       └── java/com/sobhy/rag_assignment/
│           └── RagAssignmentApplicationTests.java
│
├── postman collection/
│   └── RAG Assignment.postman_collection.json
│
├── sample data/
│   └── test1.pdf
│
├── .gitattributes
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## 📂 Sample Documents

Test documents are in the `sample data/` directory:

| File | Type | Topic |
|---|---|---|
| `test1.pdf` | PDF | Sample document for testing RAG pipeline |

---

## 🧪 Postman Collection

Import the collection from:

```
postman collection/RAG Assignment.postman_collection.json
```

Includes ready-to-use requests for:
- ✅ Health Check
- ✅ Document Ingestion
- ✅ Ask Question

---

## 📝 Notes

- All embeddings are generated **locally** using `nomic-embed-text` — no external embedding API calls.
- Qdrant stores vectors and handles cosine similarity search.
- Answers are strictly grounded in retrieved document chunks — no hallucination from general knowledge.
- The entire pipeline is **pure Java** — no Python microservices involved.
