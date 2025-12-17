package com.sybanh.task_management_api.demo_task_management_api.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.category.CategoryRequestDto;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.CategoryResponse;
import com.sybanh.task_management_api.demo_task_management_api.entity.Category;
import com.sybanh.task_management_api.demo_task_management_api.exception.ResourceNotFoundException;
import com.sybanh.task_management_api.demo_task_management_api.mapper.CategoryMapper;
import com.sybanh.task_management_api.demo_task_management_api.repository.CategoryRepository;
import com.sybanh.task_management_api.demo_task_management_api.service.CategoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponse createCategory(CategoryRequestDto categoryRequestDto) {
        Category category = categoryMapper.toCategoryEntity(categoryRequestDto);
        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toCategoryDto(savedCategory);
    }

    @Override
    public List<CategoryResponse> getCategories(Long ownerId) {
        List<Category> categories = categoryRepository.findByOwnerId(ownerId);
        if (categories.isEmpty()) {
            throw new ResourceNotFoundException("No categories found for owner with id: " + ownerId);
        }
        return categories.stream()
                .map(category -> categoryMapper.toCategoryDto(category))
                .toList();
    }

    @Override
    public CategoryResponse getCategoryById(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));
        return categoryMapper.toCategoryDto(category);
    }

    @Override
    public CategoryResponse updateCategoryById(Long categoryId, CategoryRequestDto categoryRequestDto) {
        Category updateCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));
        updateCategory.setName(categoryRequestDto.getName());
        updateCategory.setDescription(categoryRequestDto.getDescription());
        categoryRepository.save(updateCategory);
        return categoryMapper.toCategoryDto(updateCategory);
    }

    @Override
    public void deleteCategoryById(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));
        categoryRepository.delete(category);
    }

}
