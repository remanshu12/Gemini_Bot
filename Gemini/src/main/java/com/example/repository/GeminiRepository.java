package com.example.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.model.GeminiModel;

public interface GeminiRepository extends MongoRepository<GeminiModel, String> {

}
