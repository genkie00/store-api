package com.project.store_api.dto.response;

import lombok.Data;

@Data
public class CartItemResponseDto {

    private Long productId;

    private String productName;

    private Double price;

    private Integer quantity;

    private Double subTotal;

}
