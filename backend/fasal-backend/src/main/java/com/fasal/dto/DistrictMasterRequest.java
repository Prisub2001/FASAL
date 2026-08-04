package com.fasal.dto;

import lombok.Data;

@Data
public class DistrictMasterRequest {
    private String districtCode;
    private String stateCode;
    private String stateName;
    private String districtName;
    private String latitude;
    private String longitude;
}
