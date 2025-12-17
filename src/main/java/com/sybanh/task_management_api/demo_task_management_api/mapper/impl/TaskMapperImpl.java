package com.sybanh.task_management_api.demo_task_management_api.mapper.impl;

import org.springframework.stereotype.Component;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.task.TaskCreationDto;
import com.sybanh.task_management_api.demo_task_management_api.dtos.request.task.UpdateTaskRequest;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.TaskDto;
import com.sybanh.task_management_api.demo_task_management_api.entity.Category;
import com.sybanh.task_management_api.demo_task_management_api.entity.Task;
import com.sybanh.task_management_api.demo_task_management_api.enums.TaskStatus;
import com.sybanh.task_management_api.demo_task_management_api.mapper.TaskMapper;
import com.sybanh.task_management_api.demo_task_management_api.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TaskMapperImpl implements TaskMapper {

    private final CategoryRepository categoryRepository;

    @Override
    public Task toTaskEntity(TaskCreationDto taskRequest) {
        if (taskRequest == null) {
            return null;
        }
        Task task = new Task();
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setDeadline(taskRequest.getDeadline());
        task.setPriority(taskRequest.getPriority());
        task.setStatus(TaskStatus.PENDING);
        return task;
    }

    @Override
    public TaskDto toTaskDto(Task task) {
        if (task == null) {
            return null;
        }
        TaskDto taskResponse = TaskDto.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .deadline(task.getDeadline())
                .priority(task.getPriority())
                .status(task.getStatus())
                .userId(task.getUser().getId())
                .categoryId(task.getCategory().getId())
                .build();
        return taskResponse;
    }

    @Override
    public void updateTaskFromRequest(Task task, UpdateTaskRequest updateTaskRequest) {
        if (updateTaskRequest == null)
            return;
        task.setTitle(updateTaskRequest.getTitle());
        task.setDescription(updateTaskRequest.getDescription());
        task.setDeadline(updateTaskRequest.getDeadline());
        task.setPriority(updateTaskRequest.getPriority());
        Category category = categoryRepository.findById(updateTaskRequest.getCategoryId()).orElseThrow(
                () -> new RuntimeException("Category not found with id: " + updateTaskRequest.getCategoryId()));
        task.setCategory(category);
    }

}