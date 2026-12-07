package com.app.chatbotservice.controller;


import com.app.chatbotservice.agents.AiAgent;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
public class ChatbotController {

    private final AiAgent aiAgent;

    ChatbotController(AiAgent aiAgent) {
        this.aiAgent = aiAgent;
    }


    @GetMapping(value = "/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(@RequestParam(name = "query", defaultValue = "Bonjour") String query) {
        String conversationId = "chatbot";
        return aiAgent.chat(query, conversationId);
    }
}
