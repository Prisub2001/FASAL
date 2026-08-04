package com.fasal.dto.request;

import lombok.Data;

@Data
public class DistrictMasterRequest {
    private String districtCode;
    private String stateCode;
    private String stateName;
    private String districtName;
    private Double latitude;
    private Double longitude;
}
