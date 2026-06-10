package com.sobhy.rag_assignment.model;

import lombok.Data;

import java.util.List;

@Data
public class EmbeddingResponse {

    private List<Double> embedding;
}