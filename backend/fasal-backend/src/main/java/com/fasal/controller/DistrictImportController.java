package com.fasal.controller;

import com.fasal.service.DistrictImportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DistrictImportController {
    private final DistrictImportService service;

    @PostMapping("api/v1/district/import")
    public String importDistricts() throws Exception{
        service.importDistricts();
        return "District Import Completed";
    }
}
