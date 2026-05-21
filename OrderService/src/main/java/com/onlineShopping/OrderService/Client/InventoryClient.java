package com.onlineShopping.OrderService.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = "inventory-service", url = "http://localhost:8082/api/inventory")
public interface InventoryClient {

    @GetMapping("/available")
    boolean isAvailable(@RequestParam String skuCode, @RequestParam Integer quantity);
}
