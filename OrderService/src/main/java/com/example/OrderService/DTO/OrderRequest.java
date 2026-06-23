package com.example.OrderService.DTO;

import lombok.Data;

@Data
public class OrderRequest {

    private Long productId;
    private Integer quantity;
    private Double price;
}
