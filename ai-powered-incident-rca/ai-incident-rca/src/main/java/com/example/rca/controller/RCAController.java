package com.example.rca.controller;

import com.example.rca.model.IncidentRequest;
import com.example.rca.model.IncidentState;
import com.example.rca.workflow.WorkflowService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analyze")
public class RCAController {

    private final WorkflowService workflowService;

    public RCAController(
            WorkflowService workflowService
    ) {
        this.workflowService = workflowService;
    }

    @PostMapping
    public IncidentState analyze(
            @RequestBody IncidentRequest request
    ) {

        return workflowService.execute(
                request.getQuery()
        );
    }
}
