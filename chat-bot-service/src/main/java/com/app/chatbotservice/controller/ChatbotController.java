package com.app.chatbotservice.controller;


import com.app.chatbotservice.agents.AiAgent;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatbotController {

    private final AiAgent aiAgent;

    ChatbotController(AiAgent aiAgent) {
        this.aiAgent = aiAgent;
    }

    /** Réservé aux administrateurs ; chaque utilisateur a sa propre mémoire de conversation. */
    @GetMapping(value = "/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(@RequestParam(name = "query", defaultValue = "Bonjour") Prompt query) {
        String conversationId = "chatbot";
        return aiAgent.chat(query, conversationId);
    }
}
