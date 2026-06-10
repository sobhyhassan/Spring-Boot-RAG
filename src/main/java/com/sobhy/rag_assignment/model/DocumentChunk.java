package com.sobhy.rag_assignment.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class DocumentChunk {

    private String id;

    private String fileName;

    private int chunkIndex;

    private String text;

    private List<Double> embedding;
}