package com.example.inventory.domain;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Dealer {

    @Id
    @GeneratedValue
    private UUID id;

    private String tenantId;
    private String name;
    private String email;

    @Enumerated(EnumType.STRING)
    private SubscriptionType subscriptionType;
}