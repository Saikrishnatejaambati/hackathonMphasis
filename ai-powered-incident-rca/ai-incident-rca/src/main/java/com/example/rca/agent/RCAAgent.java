package com.example.rca.agent;

import com.example.rca.model.IncidentState;
import com.example.rca.service.LLMService;
import org.springframework.stereotype.Component;

@Component
public class RCAAgent {

    private final LLMService llmService;

    public RCAAgent(
            LLMService llmService
    ) {
        this.llmService = llmService;
    }

    public void execute(
            IncidentState state
    ) {

        String context = """
                LOGS:
                %s

                METRICS:
                %s

                ALERTS:
                %s
                """.formatted(
                state.getLogs(),
                state.getMetrics(),
                state.getAlerts()
        );

        String analysis =
                llmService.analyzeIncident(
                        context
                );

        state.setAnalysis(analysis);

        System.out.println("\n[RCA AGENT]");
        System.out.println(analysis);
    }
}