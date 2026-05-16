package com.example.rca.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RetrievalService {

    private final VectorStore logsVectorStore;
    private final VectorStore metricsVectorStore;
    private final VectorStore alertsVectorStore;

    public RetrievalService(

            @Qualifier("logsVectorStore")
            VectorStore logsVectorStore,

            @Qualifier("metricsVectorStore")
            VectorStore metricsVectorStore,

            @Qualifier("alertsVectorStore")
            VectorStore alertsVectorStore
    ) {

        this.logsVectorStore = logsVectorStore;
        this.metricsVectorStore = metricsVectorStore;
        this.alertsVectorStore = alertsVectorStore;
    }

    public String retrieveLogs(String query) {

        return search(
                logsVectorStore,
                query
        );
    }

    public String retrieveMetrics(String query) {

        return search(
                metricsVectorStore,
                query
        );
    }

    public String retrieveAlerts(String query) {

        return search(
                alertsVectorStore,
                query
        );
    }

    private String search(
            VectorStore store,
            String query
    ) {

        List<Document> results =
                store.similaritySearch(
                        SearchRequest.builder()
                                .query(query)
                                .topK(1)
                                .build()
                );

        if(results == null || results.isEmpty()) {
            return "No matching documents";
        }

        return results.get(0).getText();
    }
}