package com.example.backend.controler;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.backend.dto.request.ProductOfferingCreateRequest;
import com.example.backend.dto.request.ProductOfferingFilter;
import com.example.backend.dto.response.ProductOfferingResponse;
import com.example.backend.entity.ProductOfferings;
import com.example.backend.service.ProductOfferingsService;

import lombok.RequiredArgsConstructor;

@RestController()
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductOfferingsController {

    private final ProductOfferingsService productOfferingsService;

    @GetMapping("/filter")
    public ResponseEntity<List<ProductOfferings>> filter(ProductOfferingFilter filter) {
        return ResponseEntity.ok(productOfferingsService.filter(filter));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductOfferingResponse> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(productOfferingsService.getById(id));
    }

    @GetMapping()
    public ResponseEntity<List<ProductOfferingResponse>> getAll(
            @RequestParam(name = "page") Integer page, @RequestParam(name = "size") Integer size) {
        return ResponseEntity.ok(productOfferingsService.getAll(page, size));
    }

    @GetMapping("/name")
    public ResponseEntity<ProductOfferings> findByName(@RequestParam("name") String name) {
        ProductOfferings productOfferings = productOfferingsService.findByName(name);
        return ResponseEntity.ok(productOfferings);
    }

    @GetMapping("/name-color")
    public ResponseEntity<ProductOfferings> findByNameAndColor(
            @RequestParam("name") String name, @RequestParam("color") String color) {
        ProductOfferings productOfferings = productOfferingsService.findByNameAndColor(name, color);
        return ResponseEntity.ok(productOfferings);
    }

    @PostMapping()
    public ResponseEntity<ProductOfferings> create(@RequestBody ProductOfferingCreateRequest request) {
        return ResponseEntity.ok(productOfferingsService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductOfferings> update(@PathVariable("id") Long id, @RequestBody ProductOfferings request)
            throws Exception {
        return ResponseEntity.ok(productOfferingsService.update(id, request));
    }
}
