package com.example.inventory.service;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.inventory.domain.Dealer;
import com.example.inventory.domain.Vehicle;
import com.example.inventory.domain.VehicleStatus;
import com.example.inventory.repository.DealerRepository;
import com.example.inventory.repository.VehicleRepository;
import com.example.inventory.specification.VehicleSpecification;
import com.example.inventory.tenant.TenantContext;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository repo;
    private final DealerRepository dealerRepo;

    public Vehicle create(Vehicle v) {

        String tenant = TenantContext.get();

        Dealer dealer = dealerRepo.findByIdAndTenantId(v.getDealer().getId(), tenant)
                .orElseThrow(() -> new RuntimeException("Dealer not found"));

        v.setTenantId(tenant);
        v.setDealer(dealer);

        return repo.save(v);
    }

    public Page<Vehicle> search(String model, String status,
                                BigDecimal min, BigDecimal max,
                                String subscription,
                                Pageable pageable) {

        String tenant = TenantContext.get();

        Specification<Vehicle> spec =
                VehicleSpecification.filter(
                        model,
                        status != null ? VehicleStatus.valueOf(status) : null,
                        min, max, tenant
                );

        if (subscription != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.join("dealer").get("subscriptionType"), subscription)
            );
        }

        return repo.findAll(spec, pageable);
    }
}
