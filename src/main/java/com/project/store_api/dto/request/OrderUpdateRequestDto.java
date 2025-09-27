package com.project.store_api.dto.request;

import com.project.store_api.enums.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderUpdateRequestDto {

    @NotNull(message = "Order id is required.")
    private Long orderId;

    @NotNull(message = "Order status is required.")
    private OrderStatus orderStatus;
}
