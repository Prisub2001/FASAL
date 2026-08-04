package com.fasal.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DistrictMasterResponse {
    private String districtCode;
    private String stateCode;
    private String stateName;
    private String districtName;
    private Double latitude;
    private Double longitude;
}
