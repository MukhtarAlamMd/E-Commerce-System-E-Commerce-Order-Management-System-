package com.ecommerce.inventory_service.controller;

import com.ecommerce.inventory_service.dto.InventoryRequestDTO;
import com.ecommerce.inventory_service.dto.InventoryResponseDTO;
import com.ecommerce.inventory_service.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InventoryResponseDTO createInventory(
            @RequestBody @Valid InventoryRequestDTO requestDTO) {

        return inventoryService.createInventory(requestDTO);
    }

    @GetMapping("/{skuCode}")
    public InventoryResponseDTO getInventory(@PathVariable String skuCode) {

        return inventoryService.getInventoryBySkuCode(skuCode);
    }
}
