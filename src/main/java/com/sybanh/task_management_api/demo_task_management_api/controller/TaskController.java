package com.sybanh.task_management_api.demo_task_management_api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.task.TaskCreationDto;
import com.sybanh.task_management_api.demo_task_management_api.dtos.request.task.UpdateTaskRequest;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.ApiResponse;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.TaskDto;
import com.sybanh.task_management_api.demo_task_management_api.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;

    @GetMapping("/{id}")
    public ApiResponse<TaskDto> getTaskById(@PathVariable Long id) {
        TaskDto taskResponse = taskService.getTaskById(id);
        return ApiResponse.<TaskDto>builder()
                .code(HttpStatus.OK.value())
                .message("Task fetched successfully.")
                .result(taskResponse)
                .build();
    }

    @GetMapping("/{userId}")
    public ApiResponse<List<TaskDto>> getTasks(@PathVariable Long userId) {
        List<TaskDto> taskResponse = taskService.getTasks(userId);
        return ApiResponse.<List<TaskDto>>builder()
                .code(HttpStatus.OK.value())
                .message("List of tasks fetched successfully.")
                .result(taskResponse)
                .build();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<TaskDto> createNewTask(@Valid @RequestBody TaskCreationDto taskRequest) {
        TaskDto taskResponse = taskService.createTask(taskRequest);
        return ApiResponse.<TaskDto>builder()
                .code(HttpStatus.CREATED.value()) // 201
                .message("Task created successfully.")
                .result(taskResponse)
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<TaskDto> updateTaskById(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskRequest taskRequest) {
        TaskDto taskResponse = taskService.updateTaskById(id, taskRequest);
        return ApiResponse.<TaskDto>builder()
                .code(HttpStatus.OK.value())
                .message("Task updated successfully.")
                .result(taskResponse)
                .build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ApiResponse<Void> deleteTaskById(@PathVariable Long id) {
        taskService.deleteTaskById(id);
        return ApiResponse.<Void>builder()
                .code(HttpStatus.NO_CONTENT.value()) // 204
                .message("Task deleted successfully.")
                .build();
    }
}