package com.fasal.controller;

import com.fasal.common.ApiResponse;
import com.fasal.dto.DistrictMasterResponse;
import com.fasal.entity.DistrictMaster;
import com.fasal.service.DistrictMasterService;
import com.fasal.util.ResponseBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
