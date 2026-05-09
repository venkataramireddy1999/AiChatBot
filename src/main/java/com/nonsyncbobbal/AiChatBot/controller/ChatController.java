package com.nonsyncbobbal.AiChatBot.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatModel chatModel) {
        this.chatClient= ChatClient.builder(chatModel).build();
    }

    @PostMapping
    public String chat(@RequestBody String userMessage) {
        // Send the user's message to the chat model and get a response

        return chatClient
                .prompt()
                .user(userMessage)
                .options(OpenAiChatOptions.builder()
                        .maxTokens(150)
                        .temperature(0.7)
                        .build())
                .call()
                .content();
    }
}
