package com.example.inventory.domain;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue
    private UUID id;

    private String tenantId;

    @ManyToOne
    @JoinColumn(name = "dealer_id")
    private Dealer dealer;

    private String model;
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    private VehicleStatus status;
}