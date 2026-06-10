package com.sobhy.rag_assignment.service;

import com.sobhy.rag_assignment.config.QdrantProperties;
import com.sobhy.rag_assignment.model.SourceDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RetrievalService {

    private static final int TOP_K = 5;

    private final EmbeddingService embeddingService;
    private final WebClient webClient;
    private final QdrantProperties qdrantProperties;

    public List<SourceDto> search(String question) {

        List<Double> questionEmbedding =
                embeddingService.generateEmbedding(question);

        Map<String, Object> requestBody = Map.of(
                "vector", questionEmbedding,
                "limit", TOP_K,
                "with_payload", true
        );

        Map<String, Object> response =
                webClient.post()
                        .uri(
                                "http://" +
                                        qdrantProperties.getHost() +
                                        ":" +
                                        qdrantProperties.getPort() +
                                        "/collections/" +
                                        qdrantProperties.getCollection() +
                                        "/points/search"
                        )
                        .bodyValue(requestBody)
                        .retrieve()
                        .bodyToMono(Map.class)
                        .block();

        if (response == null || response.get("result") == null) {
            return List.of();
        }

        List<Map<String, Object>> results =
                (List<Map<String, Object>>) response.get("result");

        List<SourceDto> sources = new ArrayList<>();

        for (Map<String, Object> result : results) {

            Map<String, Object> payload =
                    (Map<String, Object>) result.get("payload");

            if (payload == null) {
                continue;
            }

            SourceDto source = new SourceDto(
                    (String) payload.get("fileName"),
                    ((Number) payload.get("chunkIndex")).intValue(),
                    (String) payload.get("text")
            );

            sources.add(source);
        }

        return sources;
    }
}