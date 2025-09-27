package com.project.store_api.service;

import com.project.store_api.dto.request.CategoryRequestDto;
import com.project.store_api.dto.response.CategoryResponseDto;

import java.util.List;

public interface CategoryService {

    /**
     * Add new category to the database
     * @param requestDto
     * @return
     */
    CategoryResponseDto addCategory(CategoryRequestDto requestDto);

    /**
     * Get category info
     *
     * @param categoryId
     * @return
     */
    CategoryResponseDto getCategory(Long categoryId);

    /**
     * Get a list of categories
     *
     * @return
     */
    List<CategoryResponseDto> getCategoryList();

    /**
     * Update category info
     *
     * @param categoryId
     * @param requestDto
     * @return
     */
    CategoryResponseDto updateCategory(Long categoryId, CategoryRequestDto requestDto);

    /**
     * Delete category from the database
     * 
     * @param categoryId
     */
    void deleteCategory(Long categoryId);
}
