package com.fasal.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class NasaPowerClient {
    private final RestClient restClient;

    @Value("${nasa.power.base-url}")
    private String baseUrl;

    public NasaPowerClient(RestClient restClient){
        this.restClient = restClient;
    }

    public String getWeatherData(double latitude,
                                 double longitude,
                                 String startDate,
                                 String endDate){
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("power.larc.nasa.gov")
                        .path("/api/temporal/daily/point")
                        .queryParam("parameters",
                                "T2M,T2M_MAX,T2M_MIN,RH2M,PRECTOTCORR,WS2M")
                        .queryParam("community", "AG")
                        .queryParam("longitude", longitude)
                        .queryParam("latitude", latitude)
                        .queryParam("start", startDate)
                        .queryParam("end", endDate)
                        .queryParam("format", "JSON")
                        .build())
                .retrieve()
                .body(String.class);
    }
}
