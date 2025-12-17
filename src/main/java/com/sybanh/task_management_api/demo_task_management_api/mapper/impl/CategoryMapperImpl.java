package com.sybanh.task_management_api.demo_task_management_api.mapper.impl;

import org.springframework.stereotype.Component;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.category.CategoryRequestDto;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.CategoryResponse;
import com.sybanh.task_management_api.demo_task_management_api.entity.Category;
import com.sybanh.task_management_api.demo_task_management_api.mapper.CategoryMapper;

@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public Category toCategoryEntity(CategoryRequestDto categoryRequestDto) {
        if (categoryRequestDto == null)
            return null;

        Category category = Category.builder()
                .name(categoryRequestDto.getName())
                .description(categoryRequestDto.getDescription())
                .build();

        return category;
    }

    @Override
    public CategoryResponse toCategoryDto(Category category) {
        if (category == null)
            return null;

        CategoryResponse categoryResponse = CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .ownerId(category.getOwner() != null ? category.getOwner().getId() : null)
                .build();

        return categoryResponse;
    }

}
