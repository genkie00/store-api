package com.project.store_api.mapper;

import com.project.store_api.dto.response.CartItemResponseDto;
import com.project.store_api.entity.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CartItemMapper {

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "price", source = "product.price")
    @Mapping(target = "subTotal", source = "subTotal")
    CartItemResponseDto toDto(CartItem cartItem);

    List<CartItemResponseDto> toDtoList(List<CartItem> cartItems);
}
