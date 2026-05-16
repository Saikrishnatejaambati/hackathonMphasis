package com.example.demo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rca")
@Tag(name = "RCA", description = "Root cause analysis operations")
public class RCAController {

    private final PythonAIService pythonAIService;

    public RCAController(
            PythonAIService pythonAIService
    ) {
        this.pythonAIService = pythonAIService;
    }

    @PostMapping
    @Operation(summary = "Analyze an incident query")
    public ResponseEntity<String> analyze(
            @Parameter(description = "Incident or issue details to analyze", required = true)
            @RequestParam String query
    ) {

        return pythonAIService
                .analyzeIncident(query);
    }
}
