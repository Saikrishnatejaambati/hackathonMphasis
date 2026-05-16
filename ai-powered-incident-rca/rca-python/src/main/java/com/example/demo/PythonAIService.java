package com.example.rca.service;

import com.example.rca.model.IncidentRequest;
import com.example.rca.model.PythonRCAResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PythonAIService {

    private final RestTemplate restTemplate =
            new RestTemplate();

    private static final String PYTHON_API =
            "http://localhost:8000/analyze";

    public PythonRCAResponse analyzeIncident(
            String query
    ) {

        IncidentRequest request =
                new IncidentRequest();

        request.setQuery(query);

        HttpHeaders headers =
                new HttpHeaders();

        headers.setContentType(
                MediaType.APPLICATION_JSON
        );

        HttpEntity<IncidentRequest> entity =
                new HttpEntity<>(
                        request,
                        headers
                );

        ResponseEntity<PythonRCAResponse> response =
                restTemplate.exchange(
                        PYTHON_API,
                        HttpMethod.POST,
                        entity,
                        PythonRCAResponse.class
                );

        return response.getBody();
    }
}
