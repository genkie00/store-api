package com.project.store_api.service;

import com.project.store_api.dto.request.OrderUpdateRequestDto;
import com.project.store_api.dto.response.OrderResponseDto;
import com.project.store_api.enums.OrderStatus;

import java.util.List;

public interface OrderService {

    OrderResponseDto createOrder(String username);

    List<OrderResponseDto> getOrdersList(String username);

    OrderResponseDto getOrder(String username, Long orderId);

    OrderResponseDto updateOrder(OrderUpdateRequestDto requestDto);

    List<OrderResponseDto> getAllOrdersList();
}
