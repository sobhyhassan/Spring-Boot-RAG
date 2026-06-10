package com.sobhy.rag_assignment.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "chunk")
public class ChunkingProperties {

    private int size;

    private int overlap;
}
