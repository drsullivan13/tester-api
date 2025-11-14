package com.example.tester_api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GeoClientResponse {
    private String name;
    private Double lat;
    private Double lon;
    private String country;
    private String state;
}
