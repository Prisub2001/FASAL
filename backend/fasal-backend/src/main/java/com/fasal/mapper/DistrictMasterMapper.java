package com.fasal.mapper;

import com.fasal.dto.DistrictMasterResponse;
import com.fasal.entity.DistrictMaster;

public class DistrictMasterMapper {
    private DistrictMasterMapper(){

    }

    public static DistrictMasterResponse toResponse(DistrictMaster district){
        return DistrictMasterResponse.builder()
                .districtCode(district.getDistrictCode())
                .stateCode(district.getStateCode())
                .stateName(district.getStateName())
                .districtName(district.getDistrictName())
                .latitude(district.getLatitude())
                .longitude(district.getLongitude())
                .build();
    }
}
