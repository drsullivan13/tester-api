package com.example.tester_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
    private final String OPENWEATHER_BASE_URL = "http://api.openweathermap.org";

    @Bean
    public RestClient weatherClient() {
        return RestClient.builder().baseUrl("%s/data/3.0".formatted(OPENWEATHER_BASE_URL)).build();
    }

    @Bean
    public RestClient geoClient() {
        return RestClient.builder().baseUrl("%s/geo/1.0".formatted(OPENWEATHER_BASE_URL)).build();
    }
}
