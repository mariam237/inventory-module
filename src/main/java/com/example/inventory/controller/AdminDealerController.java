package com.example.inventory.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.inventory.domain.SubscriptionType;
import com.example.inventory.repository.DealerRepository;

@RestController
@RequestMapping("/admin/dealers")
public class AdminDealerController {

    private final DealerRepository dealerRepository;

    public AdminDealerController(DealerRepository dealerRepository) {
        this.dealerRepository = dealerRepository;
    }

    @GetMapping("/countBySubscription")
    public Map<String, Long> countBySubscription(@RequestHeader("X-Role") String role) {

        if (!"GLOBAL_ADMIN".equals(role)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only GLOBAL_ADMIN allowed");
        }

        Map<String, Long> result = new HashMap<>();
        result.put("BASIC", dealerRepository.countBySubscriptionType(SubscriptionType.BASIC));
        result.put("PREMIUM", dealerRepository.countBySubscriptionType(SubscriptionType.PREMIUM));

        return result;
    }
}
