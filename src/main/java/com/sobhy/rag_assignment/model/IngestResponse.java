package com.sobhy.rag_assignment.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IngestResponse {

    private String fileName;

    private int characterCount;

    private long processingTimeMs;

    private String message;
}