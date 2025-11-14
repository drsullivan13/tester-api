package com.example.tester_api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.tester_api.model.GeoClientResponse;
import com.example.tester_api.model.GeoDataRequest;
import com.example.tester_api.model.GeoDataResponse;

@Service
public class WeatherService {
    private final RestClient geoRestClient;
    private final RestClient weatherRestClient;

    @Value("${openweather.api.key}")
    private String apiKey;

    public WeatherService(@Qualifier("geoClient") RestClient geoRestClient, @Qualifier("weatherClient") RestClient weatherRestClient) {
        this.geoRestClient = geoRestClient;
        this.weatherRestClient = weatherRestClient;
    }

    public GeoDataResponse getGeoData(GeoDataRequest request) {
        List<GeoClientResponse> responses = geoRestClient.get()
            .uri("/direct?q={city},{state}&appid={apiKey}", request.getCity(), request.getState(), apiKey)
            .retrieve()
            .body(new ParameterizedTypeReference<List<GeoClientResponse>>() {});

        if (responses == null || responses.isEmpty()) {
            throw new RuntimeException("Failed to retrieve geo data for: " + request.getCity() + ", " + request.getState());
        }

        // Take the first result from the API
        GeoClientResponse firstResult = responses.get(0);

        return GeoDataResponse.builder()
            .latitude(String.valueOf(firstResult.getLat()))
            .longitude(String.valueOf(firstResult.getLon()))
            .country(firstResult.getCountry())
            .state(firstResult.getState())
            .build();
    }




}
