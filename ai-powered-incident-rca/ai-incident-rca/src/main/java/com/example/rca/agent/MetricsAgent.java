package com.example.rca.agent;

import com.example.rca.model.IncidentState;
import com.example.rca.service.LLMService;
import com.example.rca.service.RetrievalService;
import org.springframework.stereotype.Component;

@Component
public class MetricsAgent {

    private final RetrievalService retrievalService;
    private final LLMService llmService;

    public MetricsAgent(
            RetrievalService retrievalService,
            LLMService llmService
    ) {

        this.retrievalService = retrievalService;
        this.llmService = llmService;
    }

    public void execute(
            IncidentState state
    ) {

        String metrics =
                retrievalService.retrieveMetrics(
                        state.getQuery()
                );

        String analysis =
                llmService.runAgent(
                        "Infrastructure Metrics Agent",
                        metrics
                );

        state.setMetrics(analysis);

        System.out.println("\n[METRICS AGENT]");
        System.out.println(analysis);
    }
}