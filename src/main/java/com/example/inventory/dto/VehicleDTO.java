package com.example.inventory.dto;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.Data;

@Data
public class VehicleDTO {
    private UUID id;
    private UUID dealerId;
    private String model;
    private BigDecimal price;
    private String status;
}