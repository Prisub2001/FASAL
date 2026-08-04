package com.fasal.service;

import com.fasal.dto.request.DistrictMasterRequest;
import com.fasal.dto.response.DistrictMasterResponse;

import java.util.List;

public interface DistrictMasterService {
    DistrictMasterResponse saveDistrict(DistrictMasterRequest request);

    List<DistrictMasterResponse> getAllDistricts();
}
