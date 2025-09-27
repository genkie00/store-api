package com.project.store_api.service;

import com.project.store_api.dto.request.ProductRequestDto;
import com.project.store_api.dto.response.ProductResponseDto;

import java.util.List;

public interface ProductService {

    /**
     * Add new product to the database
     *
     * @param requestDto
     * @return
     */
    ProductResponseDto addProduct(ProductRequestDto requestDto);

    /**
     * Update the product's info
     *
     * @param productId
     * @return
     */
    ProductResponseDto updateProduct(Long productId, ProductRequestDto requestDto);

    /**
     * Delete product from the database
     *
     * @param productId
     * @return
     */
    void deleteProduct(Long productId);

    /**
     * Get product's info
     *
     * @param productId
     * @return
     */
    ProductResponseDto getProduct(Long productId);

    /**
     * List's all products
     *
     * @return
     */
    List<ProductResponseDto> getProductList();

}
