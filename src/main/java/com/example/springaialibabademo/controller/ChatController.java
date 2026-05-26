package com.example.springaialibabademo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * Demonstrates three common ways of calling Qwen via Spring AI Alibaba:
 *
 *  1. GET /ai/chat            -> simple synchronous text response
 *  2. GET /ai/chat/stream     -> streaming response over Server-Sent Events
 *  3. GET /ai/chat/joke       -> chat with a system prompt (role play)
 */
@RestController
@RequestMapping("/ai")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("You are a helpful assistant. Answer concisely in the user's language.")
                .build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam(value = "message", defaultValue = "你好，介绍一下你自己") String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    @GetMapping(value = "/chat/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestParam(value = "message", defaultValue = "用三句话讲一下 Spring AI") String message) {
        return chatClient.prompt()
                .user(message)
                .stream()
                .content();
    }

    @GetMapping("/chat/joke")
    public ChatResponse joke(@RequestParam(value = "topic", defaultValue = "Java 程序员") String topic) {
        return chatClient.prompt()
                .system("You are a stand-up comedian. Always reply with exactly one short joke.")
                .user("讲一个关于 " + topic + " 的笑话")
                .call()
                .chatResponse();
    }
}
