package com.example.rca.agent;

import com.example.rca.model.IncidentState;
import com.example.rca.service.RetrievalService;
import org.springframework.stereotype.Component;

@Component
public class LogAgent {

    private final RetrievalService retrievalService;

    public LogAgent(
            RetrievalService retrievalService
    ) {
        this.retrievalService = retrievalService;
    }

    public void execute(
            IncidentState state
    ) {

        String logs =
                retrievalService.retrieveLogs(
                        state.getQuery()
                );

        state.setLogs(logs);

        System.out.println("\n[LOG AGENT]");
        System.out.println(logs);
    }
}