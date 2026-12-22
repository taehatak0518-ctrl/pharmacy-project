package com.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MetaDto {
    @JsonProperty("total_count")
    private Integer totalCount;
}
