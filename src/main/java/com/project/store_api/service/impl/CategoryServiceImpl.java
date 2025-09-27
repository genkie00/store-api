package com.project.store_api.service.impl;

import com.project.store_api.dto.request.CategoryRequestDto;
import com.project.store_api.dto.response.CategoryResponseDto;
import com.project.store_api.entity.Category;
import com.project.store_api.exception.EntityNotFoundException;
import com.project.store_api.mapper.CategoryMapper;
import com.project.store_api.repository.CategoryRepository;
import com.project.store_api.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    private final CategoryMapper categoryMapper;

    @Override
    @Transactional
    public CategoryResponseDto addCategory(CategoryRequestDto requestDto) {
        Category category = new Category();
        category.setName(requestDto.getName());
        return categoryMapper.toDto(categoryRepository.save(category));
    }

    @Override
    public CategoryResponseDto getCategory(Long categoryId) {
        return categoryMapper.toDto(findCategoryById(categoryId));
    }

    @Override
    public List<CategoryResponseDto> getCategoryList() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public CategoryResponseDto updateCategory(Long categoryId, CategoryRequestDto requestDto) {
        Category category = findCategoryById(categoryId);
        category.setName(requestDto.getName());
        return categoryMapper.toDto(categoryRepository.save(category));
    }

    @Override
    @Transactional
    public void deleteCategory(Long categoryId) {
        findCategoryById(categoryId);
        categoryRepository.deleteById(categoryId);
    }

    private Category findCategoryById(Long categoryId) {
        return categoryRepository.findById(categoryId).orElseThrow(() ->
                new EntityNotFoundException("Category with id: " + categoryId + " not found."));
    }
}
