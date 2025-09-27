package com.project.store_api.service;

import com.project.store_api.dto.request.CartRequestDto;
import com.project.store_api.dto.response.CartResponseDto;

public interface CartService {

    /**
     * Get all cart items
     *
     * @return
     */
    CartResponseDto getItems(String userName);

    /**
     * Add an item to the cart
     *
     * @param requestDto
     * @return
     */
    CartResponseDto addItem(String userName, CartRequestDto requestDto);

    /**
     * Update item from the cart
     *
     * @param requestDto
     * @return
     */
    CartResponseDto updateItem(String userName, CartRequestDto requestDto);

    /**
     * Delete item from the cart
     *
     * @param productId
     * @return
     */
    void deleteItem(String userName, Long productId);

    /**
     * Delete all items from the cart
     *
     * @return
     */
    void deleteAllItems(String userName);
}
