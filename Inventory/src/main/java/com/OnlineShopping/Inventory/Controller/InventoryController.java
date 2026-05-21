package com.OnlineShopping.Inventory.Controller;

import com.OnlineShopping.Inventory.Service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/inventory")
@RequiredArgsConstructor
public class InventoryController {

        private final InventoryService inventoryService;

        @GetMapping("/available")
        @ResponseStatus(HttpStatus.OK)
        public boolean isAvailable(@RequestParam String skuCode, @RequestParam Integer quantity) {
                System.out.println("Inventory API called");
                return inventoryService.isStockAvailable(skuCode, quantity);
        }
}
