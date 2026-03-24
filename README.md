# Agente RAG Inteligente: Quarkus + LangChain4j + NotebookLM (MCP)

Este proyecto implementa un Agente de IA de nivel empresarial basado en **Java y Quarkus**. Es capaz de interactuar de forma segura con documentos privados alojados en **Google NotebookLM** utilizando el estándar **MCP (Model Context Protocol)**.

A diferencia de un chatbot tradicional, este sistema actúa como un **Agente RAG**, lo que significa que recupera información real antes de generar una respuesta, eliminando las alucinaciones y garantizando veracidad técnica.

---

## Arquitectura Técnica

* **Backend:** Java 17+ con Quarkus.
* **Orquestador de IA:** LangChain4j.
* **Modelo LLM:** Google Gemini (`gemini-2.0-flash` aunque puede soportar otros).
* **Protocolo de Conexión:** MCP (Model Context Protocol) vía `stdio`.
* **Servidor de Datos:** `notebooklm-mcp` (Python).
* **Frontend:** Interfaz web interactiva (HTML5/JS/CSS3).

---

## Requisitos Previos

Antes de comenzar, asegúrate de tener:

1. **Java 17** o superior.
2. **Python 3.10+**.
3. Una **API Key de Gemini** (u otro modelo LLM elegido).
4. La herramienta de línea de comandos de NotebookLM instalada:

   pip install notebooklm-mcp

---

## Configuración y Arranque

### Paso 1: Autenticación de Google

El servidor MCP necesita acceso a tu cuenta. Ejecuta en tu terminal:

    nlm login

### Paso 2: Configuración de la API Key

Edita `src/main/resources/application.properties`:

    quarkus.langchain4j.ai.gemini.api-key=TU_API_KEY_AQUÍ

### Paso 3: Ejecución

Arranca el proyecto:

    ./mvnw clean compile quarkus:dev

---

## Cómo usar el Asistente

Accede a: http://localhost:8080

### Capacidades del Agente:

**Consultas Técnicas:** Basadas en tus fuentes.

**Modo Agente Total:** Puedes pedirle acciones administrativas como:

- "Lista todos mis cuadernos".
- "Crea un cuaderno nuevo llamado Proyecto X".
- "Añade esta URL como fuente".

---

## Sistema Anti-Alucinaciones

El agente utiliza un Prompt Híbrido de seguridad:

- **Prioridad de Herramientas:** Ante preguntas de contenido, el agente DEBE usar `notebook_query`.
- **Restricción Estricta:** Si la información no está en los documentos, el agente responderá "No tengo esa información".
- **Contexto Real:** Se prioriza el contenido del cuaderno sobre el conocimiento general del modelo.