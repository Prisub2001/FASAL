package com.fasal.service.impl;

import com.fasal.dto.DistrictMasterResponse;
import com.fasal.mapper.DistrictMasterMapper;
import com.fasal.repository.DistrictMasterRepositry;
import com.fasal.service.DistrictMasterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DistrictMasterServiceImpl implements DistrictMasterService{
    private final DistrictMasterRepositry repositry;

    @Override
    public List<DistrictMasterResponse> getAllDistricts(){
        return repositry.findAll()
                .stream()
                .map(DistrictMasterMapper::toResponse)
                .toList();
    }
}
