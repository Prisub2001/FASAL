package com.fasal.mapper;

import com.fasal.dto.DistrictMasterRequest;
import com.fasal.dto.DistrictMasterResponse;
import com.fasal.entity.DistrictMaster;

public class DistrictMasterMapper {
    private DistrictMasterMapper(){

    }

    public static DistrictMaster toEntity(DistrictMasterRequest request){

        return DistrictMaster.builder()
                .districtCode(request.getDistrictCode())
                .stateCode(request.getStateCode())
                .stateName(request.getStateName())
                .districtName(request.getDistrictName())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
//                .active(true)
                .build();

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
