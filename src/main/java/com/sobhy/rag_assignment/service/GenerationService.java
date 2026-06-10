package com.sobhy.rag_assignment.service;

import com.sobhy.rag_assignment.config.GroqProperties;
import com.sobhy.rag_assignment.model.SourceDto;
import com.sobhy.rag_assignment.util.PromptBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GenerationService {

    private final WebClient webClient;
    private final GroqProperties groqProperties;

    public String generateAnswer(
            String question,
            List<SourceDto> sources
    ) {

        String prompt =
                PromptBuilder.buildPrompt(
                        question,
                        sources
                );

        Map<String, Object> requestBody = Map.of(
                "model", groqProperties.getModel(),
                "messages", List.of(
                        Map.of(
                                "role", "user",
                                "content", prompt
                        )
                )
        );

        Map<String, Object> response =
                webClient.post()
                        .uri(
                                groqProperties.getBaseUrl()
                                        + "/chat/completions"
                        )
                        .header(
                                "Authorization",
                                "Bearer " + groqProperties.getApiKey()
                        )
                        .bodyValue(requestBody)
                        .retrieve()
                        .bodyToMono(Map.class)
                        .block();

        List<Map<String, Object>> choices =
                (List<Map<String, Object>>) response.get("choices");

        Map<String, Object> firstChoice =
                choices.getFirst();

        Map<String, Object> message =
                (Map<String, Object>) firstChoice.get("message");

        return (String) message.get("content");
    }
}
