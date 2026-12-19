package com.example.backend.service;

import java.util.List;

import com.example.backend.dto.request.ProductOfferingCreateRequest;
import com.example.backend.dto.request.ProductOfferingFilter;
import com.example.backend.dto.response.ProductOfferingResponse;
import com.example.backend.entity.ProductOfferings;

public interface ProductOfferingsService {
    ProductOfferingResponse getById(Long id);

    List<ProductOfferingResponse> getAll(Integer page, Integer size);

    ProductOfferings findByName(String name);

    ProductOfferings findByNameAndColor(String name, String color);

    ProductOfferings create(ProductOfferingCreateRequest request);

    ProductOfferings update(Long id, ProductOfferings productOfferings) throws Exception;

    List<ProductOfferings> filter(ProductOfferingFilter filter);
}
