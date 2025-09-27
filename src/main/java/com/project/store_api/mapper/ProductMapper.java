package com.project.store_api.mapper;

import com.project.store_api.dto.request.ProductRequestDto;
import com.project.store_api.dto.response.ProductResponseDto;
import com.project.store_api.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "categoryId", source = "category.id")
    ProductResponseDto toDto(Product product);

    @Mapping(target = "category.id", source = "categoryId")
    Product toEntity(ProductRequestDto requestDto);
}
