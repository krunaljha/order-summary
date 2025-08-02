package com.example.ordersummary.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
public class OrderRequest {

    @JsonProperty("user_id")
    private Long userId;

    @JsonProperty("items")
    private List<Item> items;

    @Data
    public static class Item {

        @JsonProperty("product_id")
        private Long productId;

        @JsonProperty("quantity")
        private Integer quantity;

    }
}