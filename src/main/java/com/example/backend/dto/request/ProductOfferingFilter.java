package com.example.backend.dto.request;

import lombok.Getter;
import lombok.Setter;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

@Getter
@Setter
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class ProductOfferingFilter {
    private String name;
    private Long minPrice;
    private Long maxPrice;
    private String color;
    private String status;
}
