package com.example.rca.config;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.transformers.TransformersEmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class VectorConfig {

    @Bean
    @Primary
    public EmbeddingModel embeddingModel() {
        return new TransformersEmbeddingModel();
    }

    @Bean
    @Qualifier("logsVectorStore")
    public VectorStore logsVectorStore(
            EmbeddingModel embeddingModel
    ) throws Exception {

        SimpleVectorStore store =
                SimpleVectorStore.builder(embeddingModel)
                        .build();

        store.add(
                loadDocuments(
                        "src/main/resources/data/incidents.txt",
                        "=== INCIDENT ==="
                )
        );

        return store;
    }

    @Bean
    @Qualifier("metricsVectorStore")
    public VectorStore metricsVectorStore(
            EmbeddingModel embeddingModel
    ) throws Exception {

        SimpleVectorStore store =
                SimpleVectorStore.builder(embeddingModel)
                        .build();

        store.add(
                loadDocuments(
                        "src/main/resources/data/metrics.txt",
                        "=== METRICS ==="
                )
        );

        return store;
    }

    @Bean
    @Qualifier("alertsVectorStore")
    public VectorStore alertsVectorStore(
            EmbeddingModel embeddingModel
    ) throws Exception {

        SimpleVectorStore store =
                SimpleVectorStore.builder(embeddingModel)
                        .build();

        store.add(
                loadDocuments(
                        "src/main/resources/data/alerts.txt",
                        "=== ALERT ==="
                )
        );

        return store;
    }

    private List<Document> loadDocuments(
            String filePath,
            String separator
    ) throws Exception {

        String raw = Files.readString(
                Path.of(filePath)
        );

        String[] chunks = raw.split(separator);

        List<Document> docs = new ArrayList<>();

        for(String chunk : chunks) {

            chunk = chunk.trim();

            if(!chunk.isEmpty()) {

                docs.add(
                        new Document(chunk)
                );
            }
        }

        return docs;
    }
}
