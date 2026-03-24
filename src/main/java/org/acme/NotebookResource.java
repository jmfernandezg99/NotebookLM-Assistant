package org.acme;

import io.smallrye.common.annotation.Blocking;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@Path("/api/chat")
public class NotebookResource {

    @Inject
    NotebookLMAssistant assistant;

    @GET
    @Blocking
    public String ask(@QueryParam("pregunta") String pregunta) {
        if (pregunta == null || pregunta.isBlank()) {
            return "Error: La pregunta no puede estar vacía.";
        }

        String prompt = "Eres un asistente experto en gestionar la cuenta de Google NotebookLM del usuario. " +
                "Tienes libertad para usar todas tus herramientas para crear cuadernos, subir documentos o listar información. " +
                "REGLA ESTRICTA: Cuando el usuario te haga preguntas sobre el contenido de un cuaderno, " +
                "DEBES usar obligatoriamente la herramienta 'notebook_query'. Basa tu respuesta EXCLUSIVAMENTE en la información que devuelva esa herramienta. " +
                "Si la herramienta no encuentra el dato exacto, debes responder explícitamente que no tienes la información. BAJO NINGÚN CONCEPTO debes inventar o deducir datos que no estén en los documentos. " +
                "Petición del usuario: '" + pregunta + "'";

        return assistant.chat(prompt);
    }
}