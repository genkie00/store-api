package com.project.store_api.dto.response;

import com.project.store_api.enums.OrderStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponseDto {

    private Long id;

    private OrderStatus status;

    private LocalDateTime createdAt;

    private List<OrderItemResponseDto> items;

    private Double totalAmount;
}
