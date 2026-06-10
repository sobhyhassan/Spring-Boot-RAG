package com.sobhy.rag_assignment.controller;

import com.sobhy.rag_assignment.model.DocumentChunk;
import com.sobhy.rag_assignment.model.IngestResponse;
import com.sobhy.rag_assignment.service.IngestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final IngestionService ingestionService;

    @PostMapping("/ingest")
    public IngestResponse ingest(
            @RequestParam("file") MultipartFile file
    ) {

        long startTime = System.currentTimeMillis();

        List<DocumentChunk> documentChunks =
                ingestionService.ingest(file);

        System.out.println(
                "Chunks Created = "
                        + documentChunks.size()
        );

        long processingTime =
                System.currentTimeMillis() - startTime;

        return new IngestResponse(
                file.getOriginalFilename(),
                0,
                processingTime,
                "Document processed successfully"
        );
    }
}