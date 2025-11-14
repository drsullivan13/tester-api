package com.example.tester_api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GeoDataResponse {
    private String latitude;
    private String longitude;
    private String country;
    private String state;
}
