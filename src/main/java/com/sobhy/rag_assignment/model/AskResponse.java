package com.sobhy.rag_assignment.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class AskResponse {

    private String answer;

    private List<SourceDto> sources;
}