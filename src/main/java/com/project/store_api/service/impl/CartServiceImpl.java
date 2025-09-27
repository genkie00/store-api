package com.project.store_api.service.impl;

import com.project.store_api.dto.request.CartRequestDto;
import com.project.store_api.dto.response.CartItemResponseDto;
import com.project.store_api.dto.response.CartResponseDto;
import com.project.store_api.entity.Cart;
import com.project.store_api.entity.CartItem;
import com.project.store_api.entity.Product;
import com.project.store_api.entity.User;
import com.project.store_api.exception.EntityNotFoundException;
import com.project.store_api.exception.ProductStocksException;
import com.project.store_api.mapper.CartItemMapper;
import com.project.store_api.repository.CartItemRepository;
import com.project.store_api.repository.CartRepository;
import com.project.store_api.repository.ProductRepository;
import com.project.store_api.repository.UserRepository;
import com.project.store_api.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    private final CartItemRepository cartItemRepository;

    private final UserRepository userRepository;

    private final ProductRepository productRepository;

    private final CartItemMapper cartItemMapper;

    @Override
    public CartResponseDto getItems(String userName) {
        // Get entities
        User user = getUserByName(userName);
        Cart cart = cartRepository.findByUserId(user.getId()).orElseThrow(() ->
                new EntityNotFoundException("Cart not found."));
        List<CartItem> cartItems = cartItemRepository.findAllByCartId(cart.getId());

        // Prepare response data
        List<CartItemResponseDto> cartItemResponseDtos = cartItemMapper.toDtoList(cartItems);
        Double totalAmount = getTotalAmount(cartItemResponseDtos);

        return new CartResponseDto(cartItemResponseDtos, totalAmount);
    }

    @Override
    @Transactional
    public CartResponseDto addItem(String userName, CartRequestDto requestDto) {
        // Get entities
        User user = getUserByName(userName);
        Cart cart = cartRepository.findByUserId(user.getId()).orElseGet(() ->
                {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                }
        );
        // Check if item already exist in DB perform update else, perform create
        CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), requestDto.getProductId()).orElse(null);

        if (cartItem != null) {
            return updateItem(userName, requestDto);
        } else {
            Product product = getProductById(requestDto.getProductId());

            // Check if product has stocks
            if (product.getStock() == 0) {
                throw new ProductStocksException("Product " + product.getName() + " is out of stock.");
            } else if (product.getStock() < requestDto.getQuantity()) {
                throw new ProductStocksException("Insufficient stocks for product " + product.getName());
            }

            // New item and save
            cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(requestDto.getQuantity());
            cartItem.setSubTotal(product.getPrice() * cartItem.getQuantity());
            cartItemRepository.save(cartItem);

            return getItems(userName);
        }
    }

    @Override
    @Transactional
    public CartResponseDto updateItem(String userName, CartRequestDto requestDto) {
        // Get entities
        User user = getUserByName(userName);
        Cart cart = cartRepository.findByUserId(user.getId()).orElseThrow(() ->
                new EntityNotFoundException("Cart not found."));
        CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), requestDto.getProductId())
                .orElseThrow(() -> new EntityNotFoundException("Item not found."));
        Product product = getProductById(requestDto.getProductId());
        // Check if product has stocks
        if (product.getStock() == 0) {
            throw new ProductStocksException(product.getName() + " is out of stock.");
        } else if (product.getStock() < cartItem.getQuantity() + requestDto.getQuantity()) {
            throw new ProductStocksException("Insufficient stocks for product " + product.getName());
        }
        // Add item's quantity and save
        cartItem.setQuantity(cartItem.getQuantity() + requestDto.getQuantity());
        cartItem.setSubTotal(product.getPrice() * cartItem.getQuantity());
        cartItemRepository.save(cartItem);

        return getItems(userName);
    }

    @Override
    @Transactional
    public void deleteItem(String userName, Long productId) {
        // Get entities
        User user = getUserByName(userName);
        Cart cart = cartRepository.findByUserId(user.getId()).orElseThrow(() ->
                new EntityNotFoundException("Cart not found."));
        CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), productId).orElseThrow(() ->
                new EntityNotFoundException("Item not found."));
        // Delete item
        cartItemRepository.delete(cartItem);
    }

    @Override
    @Transactional
    public void deleteAllItems(String userName) {
        // Get entities
        User user = getUserByName(userName);
        Cart cart = cartRepository.findByUserId(user.getId()).orElseThrow(() ->
                new EntityNotFoundException("Cart not found."));
        // Delete all items
        cartItemRepository.deleteAllByCartId(cart.getId());
    }

    private User getUserByName(String userName) {
        return userRepository.findByEmail(userName).orElseThrow(() ->
                new UsernameNotFoundException("User name not found."));
    }

    private Product getProductById(Long productId) {
        return productRepository.findById(productId).orElseThrow(() ->
                new EntityNotFoundException("Product not found."));
    }

    private Double getTotalAmount(List<CartItemResponseDto> cartItemResponseDtos) {
        return cartItemResponseDtos.stream()
                .mapToDouble(item ->
                        item.getPrice() * item.getQuantity())
                .sum();
    }
}
