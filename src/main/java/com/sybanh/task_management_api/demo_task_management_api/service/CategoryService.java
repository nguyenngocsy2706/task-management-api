package com.sybanh.task_management_api.demo_task_management_api.service;

import java.util.List;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.category.CategoryRequestDto;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.CategoryResponse;

public interface CategoryService {

    public CategoryResponse createCategory(CategoryRequestDto categoryRequestDto);

    public List<CategoryResponse> getCategories(Long ownerId);

    public CategoryResponse getCategoryById(Long categoryId);

    public CategoryResponse updateCategoryById(Long categoryId, CategoryRequestDto categoryRequestDto);

    public void deleteCategoryById(Long categoryId);

}
