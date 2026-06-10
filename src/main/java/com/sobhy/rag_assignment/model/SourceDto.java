package com.sobhy.rag_assignment.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SourceDto {

    private String fileName;

    private int chunkIndex;

    private String text;
}
