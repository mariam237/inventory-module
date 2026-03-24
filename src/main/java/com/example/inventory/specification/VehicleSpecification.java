package com.example.inventory.specification;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.criteria.Predicate;

import org.springframework.data.jpa.domain.Specification;

import com.example.inventory.domain.Vehicle;
import com.example.inventory.domain.VehicleStatus;

public class VehicleSpecification {

    public static Specification<Vehicle> filter(
            String model,
            VehicleStatus status,
            BigDecimal min,
            BigDecimal max,
            String tenantId) {

        return (root, query, cb) -> {

            List<Predicate> p = new ArrayList<>();

            p.add(cb.equal(root.get("tenantId"), tenantId));

            if (model != null)
                p.add(cb.like(cb.lower(root.get("model")), "%" + model.toLowerCase() + "%"));

            if (status != null)
                p.add(cb.equal(root.get("status"), status));

            if (min != null)
                p.add(cb.greaterThanOrEqualTo(root.get("price"), min));

            if (max != null)
                p.add(cb.lessThanOrEqualTo(root.get("price"), max));

            return cb.and(p.toArray(new Predicate[0]));
        };
    }
}