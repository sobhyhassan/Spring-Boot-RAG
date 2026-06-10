package com.sobhy.rag_assignment.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "groq")
public class GroqProperties {

    private String apiKey;

    private String baseUrl;

    private String model;
}