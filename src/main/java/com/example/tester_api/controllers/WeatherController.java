package com.example.tester_api.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.tester_api.model.GeoDataRequest;
import com.example.tester_api.model.GeoDataResponse;
import com.example.tester_api.service.WeatherService;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/geo")
    public GeoDataResponse hello(@RequestParam String city, @RequestParam String state, @RequestParam String country) {
        return weatherService.getGeoData(GeoDataRequest.builder().city(city).state(state).country(country).build());
    }
}
