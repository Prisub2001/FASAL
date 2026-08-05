package com.fasal.service.impl;

import com.fasal.entity.DistrictMaster;
import com.fasal.repository.DistrictMasterRepositry;
import com.fasal.service.DistrictImportService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DistrictImportServiceImpl implements DistrictImportService {

    private final DistrictMasterRepositry repository;

    @Override
    public void importDistricts() throws Exception{
        repository.deleteAll();

        ClassPathResource resource =
                new ClassPathResource("data/district_master.csv");

        Reader reader = new InputStreamReader(
                resource.getInputStream(),
                StandardCharsets.UTF_8
        );

        CSVParser parser =
                CSVFormat.DEFAULT
                        .builder()
                        .setHeader()
                        .setSkipHeaderRecord(true)
                        .build()
                        .parse(reader);

        List<DistrictMaster> districts = new ArrayList<>();

        for(CSVRecord record: parser){
            DistrictMaster district = DistrictMaster.builder()
                    .districtCode(record.get("districtCode"))
                    .stateName(record.get("stateName"))
                    .districtName(record.get("districtName"))
                    .latitude(Double.parseDouble(record.get("latitude")))
                    .longitude(Double.parseDouble(record.get("longitude")))
                    .build();

            districts.add(district);
        }
        repository.saveAll(districts);
    }
}
