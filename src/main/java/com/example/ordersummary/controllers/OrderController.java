package com.example.ordersummary.controllers;

import com.example.ordersummary.dtos.OrderRequest;
import com.example.ordersummary.dtos.OrderResponse;
import com.example.ordersummary.enums.OrderStatus;
import com.example.ordersummary.exceptions.InsufficientStockException;
import com.example.ordersummary.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request) {
        try {
            OrderResponse resp = orderService.placeOrder(request);
            return ResponseEntity.ok(resp);
        } catch (InsufficientStockException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                   .body(new OrderResponse(null, OrderStatus.FAILED, e.getMessage()));
        }
    }
}