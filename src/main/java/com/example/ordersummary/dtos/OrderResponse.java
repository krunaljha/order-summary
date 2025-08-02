package com.example.ordersummary.dtos;

import com.example.ordersummary.enums.OrderStatus;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderResponse {

    @JsonProperty("order_id")
    private Long orderId;

    @JsonProperty("order_status")
    private OrderStatus status;

    @JsonProperty("message")
    private String message;

    public OrderResponse(Long id, OrderStatus status, String msg) {
        orderId = id;
        this.status = status;
        message = msg;
    }
}