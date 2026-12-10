package com.example.backend.service.spec;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

import com.example.backend.entity.ProductOfferings;

public class ProductOfferingSpecifications {

    public static Specification<ProductOfferings> likeName(String name) {
        return new Specification<ProductOfferings>() {
            @Override
            public @Nullable Predicate toPredicate(
                    Root<ProductOfferings> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
                if (name == null || name.isEmpty()) {
                    return criteriaBuilder.conjunction();
                }
                return criteriaBuilder.like(root.get("name"), "%" + name + "%");
            }
        };
    }

    public static Specification<ProductOfferings> maxPrice(Long price) {
        return new Specification<ProductOfferings>() {
            @Override
            public @Nullable Predicate toPredicate(
                    Root<ProductOfferings> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
                if (price == null) {
                    return criteriaBuilder.conjunction();
                }
                return criteriaBuilder.lessThanOrEqualTo(root.get("price"), price);
            }
        };
    }
}
