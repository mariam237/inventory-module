package com.example.inventory.controller;

import com.example.inventory.dto.DealerDTO;
import com.example.inventory.service.DealerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/dealers")
@RequiredArgsConstructor
public class DealerController {

    private final DealerService service;

    @PostMapping
    public DealerDTO create(@RequestBody DealerDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public DealerDTO get(@PathVariable UUID id) {
        return service.get(id);
    }

    @GetMapping
    public Page<DealerDTO> list(Pageable pageable) {
        return service.list(pageable);
    }

    @PatchMapping("/{id}")
    public DealerDTO update(@PathVariable UUID id,
                            @RequestBody DealerDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}