package com.project.store_api.mapper;

import com.project.store_api.dto.response.OrderResponseDto;
import com.project.store_api.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {OrderItemMapper.class})
public interface OrderMapper {

    OrderResponseDto toDto(Order order);

}
