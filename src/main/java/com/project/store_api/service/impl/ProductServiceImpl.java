package com.project.store_api.service.impl;

import com.project.store_api.dto.request.ProductRequestDto;
import com.project.store_api.dto.response.ProductResponseDto;
import com.project.store_api.entity.Product;
import com.project.store_api.exception.NoChangeDetectedException;
import com.project.store_api.exception.EntityNotFoundException;
import com.project.store_api.mapper.ProductMapper;
import com.project.store_api.repository.ProductRepository;
import com.project.store_api.service.ProductService;
import com.project.store_api.util.EntityUpdatesUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    private final ProductMapper productMapper;

    @Override
    @Transactional
    public ProductResponseDto addProduct(ProductRequestDto requestDto) {
        Product product = productMapper.toEntity(requestDto);
        return productMapper.toDto(productRepository.save(product));
    }

    @Override
    @Transactional
    public ProductResponseDto updateProduct(Long productId, ProductRequestDto requestDto) {
        Product product = findProductById(productId);
        Boolean hasUpdates = applyProductChange(product, requestDto);
        if (!hasUpdates){
            throw new NoChangeDetectedException("No data changes were detected.");
        }
        return productMapper.toDto(productRepository.save(product));
    }

    @Override
    @Transactional
    public void deleteProduct(Long productId) {
        findProductById(productId);
        productRepository.deleteById(productId);
    }

    @Override
    public ProductResponseDto getProduct(Long productId) {
        Product product = findProductById(productId);
        return productMapper.toDto(product);
    }

    @Override
    public List<ProductResponseDto> getProductList() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDto)
                .toList();
    }

    private Product findProductById(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow(() ->
                new EntityNotFoundException("Product with id: " + productId + " not found."));
        return product;
    }

    private Boolean applyProductChange(Product product, ProductRequestDto requestDto) {
        Boolean updated = false;
        updated |= EntityUpdatesUtil.updateIfChanged(product::getName, product::setName, requestDto.getName());
        updated |= EntityUpdatesUtil.updateIfChanged(product::getDescription, product::setDescription, requestDto.getDescription());
        updated |= EntityUpdatesUtil.updateIfChanged(product::getPrice, product::setPrice, requestDto.getPrice());
        updated |= EntityUpdatesUtil.updateIfChanged(product::getStock, product::setStock, requestDto.getStock());
        return updated;
    }
}
