package com.sobhy.rag_assignment.service;

import com.sobhy.rag_assignment.model.AskResponse;
import com.sobhy.rag_assignment.model.SourceDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RagService {

    private final RetrievalService retrievalService;
    private final GenerationService generationService;

    public AskResponse ask(String question) {

        List<SourceDto> sources =
                retrievalService.search(question);

        String answer =
                generationService.generateAnswer(
                        question,
                        sources
                );

        return new AskResponse(
                answer,
                sources
        );
    }
}