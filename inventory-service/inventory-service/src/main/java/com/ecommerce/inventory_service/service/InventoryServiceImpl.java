package com.ecommerce.inventory_service.service;

import com.ecommerce.inventory_service.dto.InventoryRequestDTO;
import com.ecommerce.inventory_service.dto.InventoryResponseDTO;
import com.ecommerce.inventory_service.entity.Inventory;
import com.ecommerce.inventory_service.exception.ResourceNotFoundException;
import com.ecommerce.inventory_service.repostory.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    @Override
    public InventoryResponseDTO createInventory(InventoryRequestDTO requestDTO) {

        Inventory inventory = Inventory.builder()
                .skuCode(requestDTO.getSkuCode())
                .quantity(requestDTO.getQuantity())
                .build();

        Inventory savedInventory = inventoryRepository.save(inventory);

        return InventoryResponseDTO.builder()
                .skuCode(savedInventory.getSkuCode())
                .quantity(savedInventory.getQuantity())
                .build();
    }

    @Override
    public InventoryResponseDTO getInventoryBySkuCode(String skuCode) {

        Inventory inventory = inventoryRepository.findBySkuCode(skuCode)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found for SKU: " + skuCode));

        return InventoryResponseDTO.builder()
                .skuCode(inventory.getSkuCode())
                .quantity(inventory.getQuantity())
                .build();
    }
}
