package com.sobhy.rag_assignment.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmbeddingRequest {

    private String model;

    private String prompt;
}
