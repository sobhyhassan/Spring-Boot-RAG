package com.sobhy.rag_assignment.service;

import com.sobhy.rag_assignment.config.QdrantProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;
import com.sobhy.rag_assignment.model.DocumentChunk;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QdrantService {

    private static final int VECTOR_SIZE = 768;

    private final WebClient webClient;
    private final QdrantProperties qdrantProperties;

    public void createCollectionIfNotExists() {

        Map<String, Object> requestBody = Map.of(
                "vectors",
                Map.of(
                        "size", VECTOR_SIZE,
                        "distance", "Cosine"
                )
        );

        webClient.put()
                .uri(
                        "http://" +
                                qdrantProperties.getHost() +
                                ":" +
                                qdrantProperties.getPort() +
                                "/collections/" +
                                qdrantProperties.getCollection()
                )
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    public void storeChunks(List<DocumentChunk> chunks) {

        List<Map<String, Object>> points = chunks.stream()
                .map(chunk -> Map.of(
                        "id", chunk.getId(),
                        "vector", chunk.getEmbedding(),
                        "payload", Map.of(
                                "fileName", chunk.getFileName(),
                                "chunkIndex", chunk.getChunkIndex(),
                                "text", chunk.getText()
                        )
                ))
                .toList();

        Map<String, Object> requestBody = Map.of(
                "points", points
        );

        webClient.put()
                .uri(
                        "http://" +
                                qdrantProperties.getHost() +
                                ":" +
                                qdrantProperties.getPort() +
                                "/collections/" +
                                qdrantProperties.getCollection() +
                                "/points"
                )
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}