package com.project.store_api.controller;

import com.project.store_api.dto.request.OrderUpdateRequestDto;
import com.project.store_api.dto.response.OrderResponseDto;
import com.project.store_api.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponseDto> createOrder(Authentication authentication) {
        return ResponseEntity.ok(orderService.createOrder(authentication.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDto> getOrder(Authentication authentication,
                                                     @PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrder(authentication.getName(), id));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDto>> getOrderList(Authentication authentication) {
        return ResponseEntity.ok(orderService.getOrdersList(authentication.getName()));
    }

    @PutMapping
    public ResponseEntity<OrderResponseDto> updateOrderStatus(@Valid @RequestBody OrderUpdateRequestDto requestDto) {
        return ResponseEntity.ok(orderService.updateOrder(requestDto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<OrderResponseDto>> getAllOrdersList() {
        return ResponseEntity.ok(orderService.getAllOrdersList());
    }


}
