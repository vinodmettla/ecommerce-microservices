package com.ecommerce.inventory.factory;

import com.ecommerce.inventory.model.ProductBatch;
import com.ecommerce.inventory.repository.ProductBatchRepository;

import java.util.Map;

public interface InventoryHandler {
    Map<String, Object> reserve(ProductBatchRepository repository, Long productId, int quantity);
}

