package com.example.rca.agent;

import com.example.rca.model.IncidentState;
import com.example.rca.service.LLMService;
import com.example.rca.service.RetrievalService;
import org.springframework.stereotype.Component;

@Component
public class AlertAgent {

    private final RetrievalService retrievalService;
    private final LLMService llmService;

    public AlertAgent(
            RetrievalService retrievalService,
            LLMService llmService
    ) {

        this.retrievalService = retrievalService;
        this.llmService = llmService;
    }

    public void execute(
            IncidentState state
    ) {

        String alerts =
                retrievalService.retrieveAlerts(
                        state.getQuery()
                );

        String analysis =
                llmService.runAgent(
                        "Alert Correlation Agent",
                        alerts
                );

        state.setAlerts(analysis);

        System.out.println("\n[ALERT AGENT]");
        System.out.println(analysis);
    }
}