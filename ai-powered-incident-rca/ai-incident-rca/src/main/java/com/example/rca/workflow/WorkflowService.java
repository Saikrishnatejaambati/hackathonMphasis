package com.example.rca.workflow;

import com.example.rca.agent.*;
import com.example.rca.model.IncidentState;
import org.springframework.stereotype.Service;

@Service
public class WorkflowService {

    private final LogAgent logAgent;
    private final MetricsAgent metricsAgent;
    private final AlertAgent alertAgent;
    private final RCAAgent rcaAgent;
    private final SummaryAgent summaryAgent;
    private final ApprovalAgent approvalAgent;

    public WorkflowService(
            LogAgent logAgent,
            MetricsAgent metricsAgent,
            AlertAgent alertAgent,
            RCAAgent rcaAgent,
            SummaryAgent summaryAgent,
            ApprovalAgent approvalAgent
    ) {
        this.logAgent = logAgent;
        this.metricsAgent = metricsAgent;
        this.alertAgent = alertAgent;
        this.rcaAgent = rcaAgent;
        this.summaryAgent = summaryAgent;
        this.approvalAgent = approvalAgent;
    }

    public IncidentState execute(String query) {
        IncidentState state = IncidentState.builder()
                .query(query)
                .build();

        logAgent.execute(state);
        metricsAgent.execute(state);
        alertAgent.execute(state);
        rcaAgent.execute(state);

        approvalAgent.execute(state);

        if(Boolean.TRUE.equals(
                state.getHumanApproved()
        )) {

            summaryAgent.execute(state);

        } else {

            state.setSummary(
                    "RCA rejected by analyst."
            );
        }

        return state;
    }
}
