package com.OnlineShopping.Inventory.Service;

import com.OnlineShopping.Inventory.Repository.Inventory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

        private final Inventory inventory;

        public boolean isStockAvailable(String skuCode, Integer quantity) {
                return  inventory.existsBySkuCodeAndQuantityGreaterThanEqual(skuCode,quantity);
        }
}
