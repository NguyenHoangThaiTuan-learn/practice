package com.example.backend.dto.response;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductOfferingResponse implements Serializable {
    private Long id;

    private String name;

    private Long price;

    private String color;
}
