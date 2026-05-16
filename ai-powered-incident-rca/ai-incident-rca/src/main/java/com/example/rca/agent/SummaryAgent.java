package com.example.rca.agent;

import com.example.rca.model.IncidentState;
import com.example.rca.service.LLMService;
import org.springframework.stereotype.Component;

@Component
public class SummaryAgent {

    private final LLMService llmService;

    public SummaryAgent(
            LLMService llmService
    ) {
        this.llmService = llmService;
    }

    public void execute(
            IncidentState state
    ) {

        String summary =
                llmService.summarize(
                        state.getAnalysis()
                );

        state.setSummary(summary);

        System.out.println("\n[SUMMARY AGENT]");
        System.out.println(summary);
    }
}