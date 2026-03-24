package com.example.inventory.mapper;

import com.example.inventory.domain.*;
import com.example.inventory.dto.DealerDTO;
import org.springframework.stereotype.Component;

@Component
public class DealerMapper {

    public Dealer toEntity(DealerDTO dto) {
        Dealer d = new Dealer();
        d.setName(dto.getName());
        d.setEmail(dto.getEmail());

        if (dto.getSubscriptionType() != null) {
            d.setSubscriptionType(
                SubscriptionType.valueOf(dto.getSubscriptionType())
            );
        }

        return d;
    }

    public DealerDTO toDTO(Dealer d) {
        DealerDTO dto = new DealerDTO();
        dto.setId(d.getId());
        dto.setName(d.getName());
        dto.setEmail(d.getEmail());

        if (d.getSubscriptionType() != null) {
            dto.setSubscriptionType(d.getSubscriptionType().name());
        }

        return dto;
    }
}