package com.project.store_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class CartResponseDto {

    private List<CartItemResponseDto> items;

    private Double totalAmount;
}
