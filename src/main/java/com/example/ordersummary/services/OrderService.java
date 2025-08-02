package com.example.ordersummary.services;

import com.example.ordersummary.dtos.OrderRequest;
import com.example.ordersummary.dtos.OrderResponse;

public interface OrderService {


    OrderResponse placeOrder(OrderRequest request);
}
