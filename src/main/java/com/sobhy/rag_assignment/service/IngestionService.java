package com.sobhy.rag_assignment.service;

import com.sobhy.rag_assignment.model.DocumentChunk;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IngestionService {

    private final DocumentParserService documentParserService;
    private final ChunkingService chunkingService;
    private final EmbeddingService embeddingService;
    private final QdrantService qdrantService;

    public List<DocumentChunk> ingest(MultipartFile file) {

        String text = documentParserService.parse(file);

        List<String> chunks =
                chunkingService.chunk(text);

        List<DocumentChunk> documentChunks =
                new ArrayList<>();

        for (int i = 0; i < chunks.size(); i++) {

            String chunkText = chunks.get(i);

            List<Double> embedding =
                    embeddingService.generateEmbedding(
                            chunkText
                    );

            DocumentChunk documentChunk =
                    new DocumentChunk(
                            UUID.randomUUID().toString(),
                            file.getOriginalFilename(),
                            i,
                            chunkText,
                            embedding
                    );

            documentChunks.add(documentChunk);
        }

        qdrantService.storeChunks(documentChunks);
        return documentChunks;
    }
}