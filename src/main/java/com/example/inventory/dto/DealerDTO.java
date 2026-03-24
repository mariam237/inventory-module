package com.example.inventory.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class DealerDTO {
    private UUID id;
    private String name;
    private String email;
    private String subscriptionType;
}