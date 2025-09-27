package com.project.store_api.service.impl;

import com.project.store_api.dto.request.OrderUpdateRequestDto;
import com.project.store_api.dto.response.OrderItemResponseDto;
import com.project.store_api.dto.response.OrderResponseDto;
import com.project.store_api.entity.*;
import com.project.store_api.enums.OrderStatus;
import com.project.store_api.exception.EntityNotFoundException;
import com.project.store_api.mapper.OrderItemMapper;
import com.project.store_api.mapper.OrderMapper;
import com.project.store_api.repository.*;
import com.project.store_api.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final CartRepository cartRepository;

    private final CartItemRepository cartItemRepository;

    private final UserRepository userRepository;

    private final ProductRepository productRepository;

    private final OrderMapper orderMapper;

    @Override
    @Transactional
    public OrderResponseDto createOrder(String username) {
        User user = userRepository.findByEmail(username).orElseThrow(() ->
                new EntityNotFoundException("User not found."));
        Cart cart = cartRepository.findByUserId(user.getId()).orElseThrow(() ->
                new EntityNotFoundException("Cart not found."));
        List<CartItem> cartItemList = cartItemRepository.findAllByCartId(cart.getId());

        if (cartItemList.isEmpty()) {
            throw new EntityNotFoundException("Cart is empty.");
        }

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());
        order.setItems(cartItemList.stream()
                .map(cartItem -> {
                    OrderItem orderItem = new OrderItem();
                    orderItem.setOrder(order);
                    orderItem.setProduct(cartItem.getProduct());
                    orderItem.setQuantity(cartItem.getQuantity());
                    orderItem.setSubTotal(cartItem.getSubTotal());
                    return orderItem;
                }).toList());
        order.setTotalAmount(order.getItems().stream()
                .mapToDouble(item -> item.getSubTotal())
                .sum());
        orderRepository.save(order);
        updateProductStocks(order);
        emptyCartItems(cart.getId());
        return getOrder(username, order.getId());
    }

    @Override
    public List<OrderResponseDto> getOrdersList(String username) {
        User user = getUserByName(username);
        List<OrderResponseDto> orderResponseDtos =  orderRepository.findAllByUserId(user.getId())
                .stream()
                .map(order -> {
                    return orderMapper.toDto(order);
                }).toList();
        return orderResponseDtos;
    }

    @Override
    public OrderResponseDto getOrder(String username, Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() ->
                new EntityNotFoundException("Order not found."));
        return orderMapper.toDto(order);
    }

    @Override
    @Transactional
    public OrderResponseDto updateOrder(OrderUpdateRequestDto requestDto) {
        Order order = orderRepository.findById(requestDto.getOrderId()).orElseThrow(() ->
                new EntityNotFoundException("Order not found."));
        order.setStatus(requestDto.getOrderStatus());
        return orderMapper.toDto(orderRepository.save(order));
    }

    @Override
    public List<OrderResponseDto> getAllOrdersList() {
        List<OrderResponseDto> orderResponseDtos = orderRepository.findAll()
                .stream()
                .map(order -> {
                    return orderMapper.toDto(order);
                }).toList();
        return orderResponseDtos;
    }

    private void updateProductStocks(Order order) {
        order.getItems().forEach(orderItem -> {
            productRepository.decrementProduct(orderItem.getQuantity(), orderItem.getProduct().getId());
        });
    }

    private void emptyCartItems(Long cartId) {
        cartItemRepository.deleteAllByCartId(cartId);
    }

    private User getUserByName(String username) {
        return userRepository.findByEmail(username).orElseThrow(() ->
                new UsernameNotFoundException("User not found."));
    }
}
