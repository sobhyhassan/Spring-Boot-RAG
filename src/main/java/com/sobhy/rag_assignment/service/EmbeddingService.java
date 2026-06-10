package com.sobhy.rag_assignment.service;

import com.sobhy.rag_assignment.config.EmbeddingProperties;
import com.sobhy.rag_assignment.model.EmbeddingRequest;
import com.sobhy.rag_assignment.model.EmbeddingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmbeddingService {

    private final WebClient webClient;
    private final EmbeddingProperties embeddingProperties;

    public List<Double> generateEmbedding(String text) {

        EmbeddingRequest request =
                new EmbeddingRequest(
                        embeddingProperties.getModel(),
                        text
                );

        EmbeddingResponse response =
                webClient.post()
                        .uri(
                                embeddingProperties.getBaseUrl()
                                        + "/api/embeddings"
                        )
                        .bodyValue(request)
                        .retrieve()
                        .bodyToMono(EmbeddingResponse.class)
                        .block();

        return response.getEmbedding();
    }
}