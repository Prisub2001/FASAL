package com.fasal.service.impl;

import com.fasal.dto.request.DistrictMasterRequest;
import com.fasal.dto.response.DistrictMasterResponse;
import com.fasal.entity.DistrictMaster;
import com.fasal.mapper.DistrictMasterMapper;
import com.fasal.repository.DistrictMasterRepositry;
import com.fasal.service.DistrictMasterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DistrictMasterServiceImpl implements DistrictMasterService{
    private final DistrictMasterRepositry repository;

    @Override
    public List<DistrictMasterResponse> getAllDistricts(){
        return repository.findAll()
                .stream()
                .map(DistrictMasterMapper::toResponse)
                .toList();
    }

    @Override
    public DistrictMasterResponse saveDistrict(DistrictMasterRequest request) {

        if(repository.existsByDistrictCode(request.getDistrictCode())){

            throw new RuntimeException("District already exists");
        }

        DistrictMaster district = DistrictMasterMapper.toEntity(request);

        DistrictMaster saved = repository.save(district);

        return DistrictMasterMapper.toResponse(saved);

    }
}
