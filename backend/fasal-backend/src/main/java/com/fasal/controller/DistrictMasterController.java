package com.fasal.controller;

import com.fasal.common.ApiResponse;
import com.fasal.dto.request.DistrictMasterRequest;
import com.fasal.dto.response.DistrictMasterResponse;
import com.fasal.service.DistrictMasterService;
import com.fasal.util.ResponseBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/districts")
@RequiredArgsConstructor
public class DistrictMasterController {
    private final DistrictMasterService districtService;

    @GetMapping
    public ApiResponse<List<DistrictMasterResponse>> getAllDistricts(){
        return ResponseBuilder.success(
                "District list fetched successfully",
                districtService.getAllDistricts()
        );
    }

    @PostMapping
    public ApiResponse<DistrictMasterResponse> saveDistrict(
            @RequestBody DistrictMasterRequest request){

        return ResponseBuilder.success(
                "District Saved Successfully",
                districtService.saveDistrict(request)
        );

    }
}
