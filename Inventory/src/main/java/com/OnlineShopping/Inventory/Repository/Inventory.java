package com.OnlineShopping.Inventory.Repository;

import com.OnlineShopping.Inventory.Model.InventoryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Inventory extends JpaRepository<InventoryModel, Long> {
    boolean existsBySkuCodeAndQuantityGreaterThanEqual(String skuCode, Integer quantity);
}
