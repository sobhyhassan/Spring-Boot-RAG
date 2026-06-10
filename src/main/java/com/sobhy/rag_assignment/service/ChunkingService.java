package com.sobhy.rag_assignment.service;

import com.sobhy.rag_assignment.config.ChunkingProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChunkingService {

    private final ChunkingProperties chunkingProperties;

    public List<String> chunk(String text) {

        List<String> chunks = new ArrayList<>();

        int start = 0;

        while (start < text.length()) {

            int end = Math.min(
                    start + chunkingProperties.getSize(),
                    text.length()
            );

            chunks.add(
                    text.substring(start, end)
            );

            start += chunkingProperties.getSize()
                    - chunkingProperties.getOverlap();
        }

        return chunks;
    }
}