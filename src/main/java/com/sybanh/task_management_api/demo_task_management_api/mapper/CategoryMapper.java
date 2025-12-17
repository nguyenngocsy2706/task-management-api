package com.sybanh.task_management_api.demo_task_management_api.mapper;

import org.mapstruct.Mapper;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.category.CategoryRequestDto;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.CategoryResponse;
import com.sybanh.task_management_api.demo_task_management_api.entity.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    public Category toCategoryEntity(CategoryRequestDto categoryRequestDto);

    public CategoryResponse toCategoryDto(Category category);
}
