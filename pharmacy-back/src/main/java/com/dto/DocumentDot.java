package com.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentDto {
    @JsonProperty("id")
    private String placeId;
    @JsonProperty("place_name" +
            "")
    private String placeName;
    @JsonProperty("address_name")
    private String addressName;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("x")
    private double longtude;
    @JsonProperty("y")
    private double latitude;
    @JsonProperty("distance")
    private double distance;
    "address_name": "경기 수원시 팔달구 인계동 208-6",
            "distance": "27",
            "id": "934223540",
            "phone": "031-236-4521",
            "place_name": "뜰",
            "x": "127.02773555464407",
            "y": "37.27711224365106"
}
