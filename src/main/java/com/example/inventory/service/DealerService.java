package com.example.inventory.service;

import com.example.inventory.domain.*;
import com.example.inventory.dto.DealerDTO;
import com.example.inventory.mapper.DealerMapper;
import com.example.inventory.repository.DealerRepository;
import com.example.inventory.tenant.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DealerService {

    private final DealerRepository repo;
    private final DealerMapper mapper;

    public DealerDTO create(DealerDTO dto) {

        Dealer dealer = mapper.toEntity(dto);
        dealer.setTenantId(TenantContext.get());

        return mapper.toDTO(repo.save(dealer));
    }

    public DealerDTO get(UUID id) {

        Dealer dealer = repo.findByIdAndTenantId(id, TenantContext.get())
                .orElseThrow(() -> new RuntimeException("Dealer not found"));

        return mapper.toDTO(dealer);
    }

    public Page<DealerDTO> list(Pageable pageable) {

        return repo.findAllByTenantId(TenantContext.get(), pageable)
                .map(mapper::toDTO);
    }

    public DealerDTO update(UUID id, DealerDTO dto) {

        Dealer dealer = repo.findByIdAndTenantId(id, TenantContext.get())
                .orElseThrow(() -> new RuntimeException("Dealer not found"));

        dealer.setName(dto.getName());
        dealer.setEmail(dto.getEmail());

        if (dto.getSubscriptionType() != null) {
            dealer.setSubscriptionType(
                SubscriptionType.valueOf(dto.getSubscriptionType())
            );
        }

        return mapper.toDTO(repo.save(dealer));
    }

    public void delete(UUID id) {

        Dealer dealer = repo.findByIdAndTenantId(id, TenantContext.get())
                .orElseThrow(() -> new RuntimeException("Dealer not found"));

        repo.delete(dealer);
    }
}