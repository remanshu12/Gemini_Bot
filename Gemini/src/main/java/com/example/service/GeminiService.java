package com.example.service;

import org.springframework.stereotype.Service;

import com.example.model.GeminiModel;
import com.example.repository.chatRepository;

@Service
public class GeminiService {

    private chatRepository chatRepository;

    public GeminiService(chatRepository chatRepository) {
        this.chatRepository = chatRepository;
    }

    public GeminiModel addRequest(GeminiModel request) {

        String response = "hi from gemeni";
        request.setResponse(response);
        return this.GeminiRepository.save(request);

    }

}
