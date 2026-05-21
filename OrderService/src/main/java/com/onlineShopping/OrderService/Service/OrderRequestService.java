package com.onlineShopping.OrderService.Service;

import com.onlineShopping.OrderService.Client.InventoryClient;
import com.onlineShopping.OrderService.DTO.OrderRequest;
import com.onlineShopping.OrderService.models.Order;
import com.onlineShopping.OrderService.repository.OrdersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderRequestService {

    private final OrdersRepository ordersRepository;
    private final InventoryClient inventoryClient;

    public void orderRequest(OrderRequest orderRequest) {

        boolean available = inventoryClient.isAvailable(orderRequest.skuCode(), orderRequest.quantity());

        if (available) {
            Order order = new Order();
            order.setOrderNumber(UUID.randomUUID().toString());
            order.setPrice(orderRequest.price());
            order.setQuantity(orderRequest.quantity());
            order.setSkuCode(orderRequest.skuCode());
            ordersRepository.save(order);
        }
        else {
                throw new RuntimeException("Product with skucode "+orderRequest.skuCode()+" is not in stock");
        }
    }
}


