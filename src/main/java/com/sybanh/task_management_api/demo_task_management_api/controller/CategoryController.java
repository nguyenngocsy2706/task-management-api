package com.sybanh.task_management_api.demo_task_management_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.category.CategoryRequestDto;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.ApiResponse;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.CategoryResponse;
import com.sybanh.task_management_api.demo_task_management_api.service.CategoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/{categoryId}")
    public ApiResponse<CategoryResponse> getCategory(@PathVariable Long categoryId) {
        CategoryResponse categoryResponse = categoryService.getCategoryById(categoryId);
        return ApiResponse.<CategoryResponse>builder()
                .code(HttpStatus.OK.value())
                .message("Category fetched successfully.")
                .result(categoryResponse)
                .build();
    }

    @GetMapping("/{userId}")
    public ApiResponse<List<CategoryResponse>> getCategoryByUserId(@PathVariable Long userId) {
        List<CategoryResponse> categoryResponse = categoryService.getCategories(userId);
        return ApiResponse.<List<CategoryResponse>>builder()
                .code(HttpStatus.OK.value())
                .message("List of categories fetched successfully.")
                .result(categoryResponse)
                .build();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<CategoryResponse> createCategory(@Valid @RequestBody CategoryRequestDto categoryRequest) {
        CategoryResponse categoryResponse = categoryService.createCategory(categoryRequest);
        return ApiResponse.<CategoryResponse>builder()
                .code(HttpStatus.CREATED.value()) // 201
                .message("Category created successfully.")
                .result(categoryResponse)
                .build();
    }

    @PutMapping("/{categoryId}")
    public ApiResponse<CategoryResponse> updateCategoryById(
            @PathVariable Long categoryId,
            @Valid @RequestBody CategoryRequestDto categoryRequest) {
        CategoryResponse categoryResponse = categoryService.updateCategoryById(categoryId, categoryRequest);
        return ApiResponse.<CategoryResponse>builder()
                .code(HttpStatus.OK.value())
                .message("Category updated successfully.")
                .result(categoryResponse)
                .build();
    }

    @DeleteMapping("/{categoryId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ApiResponse<Void> deleteCategoryById(@PathVariable Long categoryId) {
        categoryService.deleteCategoryById(categoryId);
        return ApiResponse.<Void>builder()
                .code(HttpStatus.NO_CONTENT.value()) // 204
                .message("Category deleted successfully.")
                .build();
    }
}
