package com.onlineShopping.OrderService.controller;

import com.onlineShopping.OrderService.Service.OrderRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.onlineShopping.OrderService.DTO.OrderRequest;

@RestController
@RequestMapping("api/orders")
@RequiredArgsConstructor
public class Order {

    private final OrderRequestService orderRequestService;

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public void createOrder(@RequestBody OrderRequest order) {
        orderRequestService.orderRequest(order);
    }
}
