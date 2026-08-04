package com.fasal.dto.nasa;

import lombok.Data;

import java.util.Map;

@Data
public class NasaParameterDTO {
    private Map<String, Double> T2M;
    private Map<String, Double> T2M_MAX;
    private Map<String, Double> T2M_MIN;
    private Map<String, Double> RH2M;
    private Map<String, Double> PRECTOTCORR;
    private Map<String, Double> WS2M;
}
