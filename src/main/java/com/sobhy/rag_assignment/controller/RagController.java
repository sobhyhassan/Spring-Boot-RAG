package com.sobhy.rag_assignment.controller;

import com.sobhy.rag_assignment.model.AskRequest;
import com.sobhy.rag_assignment.model.AskResponse;
import com.sobhy.rag_assignment.service.RagService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rag")
@RequiredArgsConstructor
public class RagController {

    private final RagService ragService;

    @PostMapping("/ask")
    public AskResponse ask(
            @RequestBody AskRequest request
    ) {

        return ragService.ask(
                request.getQuestion()
        );
    }
}