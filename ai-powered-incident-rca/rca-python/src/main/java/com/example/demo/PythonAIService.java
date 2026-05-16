package com.example.demo;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;

@Service
public class PythonAIService {

    private final RestTemplate restTemplate =
            new RestTemplate();

    private static final String PYTHON_API =
            "http://localhost:8000/analyze";

    public ResponseEntity<String> analyzeIncident(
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

        try {
            return restTemplate.exchange(
                        PYTHON_API,
                        HttpMethod.POST,
                        entity,
                        String.class
                );
        } catch (RestClientResponseException ex) {
            return ResponseEntity
                    .status(ex.getStatusCode())
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(ex.getResponseBodyAsString());
        }
    }
}
