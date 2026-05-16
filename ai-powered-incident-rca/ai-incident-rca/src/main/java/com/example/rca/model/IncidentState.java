package com.example.rca.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IncidentState {

    private String query;
    private String logs;
    private String metrics;
    private String alerts;
    private String analysis;
    private String summary;
    private Boolean humanApproved;
}
