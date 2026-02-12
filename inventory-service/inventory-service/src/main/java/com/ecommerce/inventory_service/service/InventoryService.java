package com.ecommerce.inventory_service.service;

import com.ecommerce.inventory_service.dto.InventoryRequestDTO;
import com.ecommerce.inventory_service.dto.InventoryResponseDTO;

public interface InventoryService {

    InventoryResponseDTO createInventory(InventoryRequestDTO requestDTO);

    InventoryResponseDTO getInventoryBySkuCode(String skuCode);
}
