package com.sobhy.rag_assignment.util;

import com.sobhy.rag_assignment.model.SourceDto;

import java.util.List;

public class PromptBuilder {

    private PromptBuilder() {
    }

    public static String buildPrompt(
            String question,
            List<SourceDto> sources
    ) {

        StringBuilder context = new StringBuilder();

        for (SourceDto source : sources) {

            context.append(source.getText())
                    .append("\n\n");
        }

        return """
                You are a helpful AI assistant.

                Answer the user's question using ONLY the provided context.

                If the answer is not present in the context, say:
                "I could not find the answer in the provided documents."

                Context:
                %s

                Question:
                %s

                Answer:
                """
                .formatted(
                        context.toString(),
                        question
                );
    }
}