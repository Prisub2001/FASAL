package com.fasal.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "district_master")
public class DistrictMaster {
    @Id
    private String id;

    @Indexed(unique = true)
    private String districtCode;
//    private String stateCode;
    private String stateName;
    private String districtName;
    private Double latitude;
    private Double longitude;
    private String active;
}
