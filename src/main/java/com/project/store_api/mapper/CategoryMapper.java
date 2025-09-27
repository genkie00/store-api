package com.project.store_api.mapper;

import com.project.store_api.dto.request.CategoryRequestDto;
import com.project.store_api.dto.response.CategoryResponseDto;
import com.project.store_api.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponseDto toDto(Category category);
    Category toEntity(CategoryRequestDto requestDto);
}
