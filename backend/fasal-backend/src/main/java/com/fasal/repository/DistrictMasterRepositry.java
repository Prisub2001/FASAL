package com.fasal.repository;

import com.fasal.entity.DistrictMaster;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface DistrictMasterRepositry extends MongoRepository<DistrictMaster, String> {
    Optional<DistrictMaster> findByDistrictCode(String districtCode);
    boolean existsByDistrictCode(String districtCode);
}
