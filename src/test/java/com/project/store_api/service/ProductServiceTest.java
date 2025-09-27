package com.project.store_api.service;

import com.project.store_api.dto.request.ProductRequestDto;
import com.project.store_api.dto.response.ProductResponseDto;
import com.project.store_api.entity.Category;
import com.project.store_api.entity.Product;
import com.project.store_api.mapper.ProductMapper;
import com.project.store_api.repository.ProductRepository;
import com.project.store_api.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @InjectMocks
    private ProductServiceImpl productService;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @Test
    void testAddProduct() {
        Product product = createProduct();
        ProductRequestDto requestDto = createProductRequestDto();
        ProductResponseDto responseDto = createProductResponseDto();

        when(productMapper.toEntity(requestDto)).thenReturn(product);
        when(productRepository.save(product)).thenReturn(product);
        when(productMapper.toDto(product)).thenReturn(responseDto);

        ProductResponseDto result = productService.addProduct(requestDto);

        assertNotNull(result);
        assertEquals("nescafe", result.getName());
        assertEquals(1L, result.getCategoryId());
        verify(productRepository, times(1)).save(product);
    }

    @Test
    void testUpdateProductSuccess() {
        Product product = createProduct();
        ProductRequestDto requestDto = createProductUpdateRequestDto();
        Product updatedProduct = createUpdatedProduct();
        ProductResponseDto responseDto = createProductUpdateResponseDto();

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(updatedProduct)).thenReturn(updatedProduct);
        when(productMapper.toDto(updatedProduct)).thenReturn(responseDto);

        ProductResponseDto result = productService.updateProduct(1L, requestDto);

        assertNotNull(result);
        assertEquals(11.0, result.getPrice());
        assertEquals(2000, result.getStock());
        verify(productRepository, times(1)).findById(1L);
        verify(productRepository, times(1)).save(updatedProduct);
    }

    private Category createCategory() {
        return Category.builder()
                .id(1L)
                .name("beverages")
                .build();
    }

    private Product createProduct() {
        return Product.builder()
                .id(1L)
                .name("nescafe")
                .description("instant coffee")
                .price(10.0)
                .stock(1000)
                .category(createCategory())
                .build();
    }

    private ProductRequestDto createProductRequestDto() {
        return ProductRequestDto.builder()
                .name("nescafe")
                .description("instant coffee")
                .price(10.0)
                .stock(1000)
                .categoryId(1L)
                .build();
    }

    private ProductResponseDto createProductResponseDto() {
        return ProductResponseDto.builder()
                .name("nescafe")
                .description("instant coffee")
                .price(10.0)
                .stock(1000)
                .categoryId(1L)
                .build();
    }

    private ProductRequestDto createProductUpdateRequestDto() {
        return ProductRequestDto.builder()
                .name("nescafe")
                .description("instant coffee")
                .price(11.0)
                .stock(2000)
                .categoryId(1L)
                .build();
    }

    private Product createUpdatedProduct() {
        return Product.builder()
                .id(1L)
                .name("nescafe")
                .description("instant coffee")
                .price(11.0)
                .stock(2000)
                .category(createCategory())
                .build();
    }

    private ProductResponseDto createProductUpdateResponseDto() {
        return ProductResponseDto.builder()
                .name("nescafe")
                .description("instant coffee")
                .price(11.0)
                .stock(2000)
                .categoryId(1L)
                .build();
    }

}
