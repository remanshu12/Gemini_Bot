package com.example.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.GeminiModel;
import com.example.service.GeminiService;

@RestController
public class GeminiController {

    private GeminiService chatService;

    public GeminiController(GeminiService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat/add")
    public GeminiModel addRequest(@RequestBody GeminiModel request) {

        return this.chatService.addRequest(request);

    }
}
