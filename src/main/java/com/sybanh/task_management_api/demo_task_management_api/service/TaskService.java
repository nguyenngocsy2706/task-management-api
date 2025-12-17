package com.sybanh.task_management_api.demo_task_management_api.service;

import java.util.List;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.task.TaskCreationDto;
import com.sybanh.task_management_api.demo_task_management_api.dtos.request.task.UpdateTaskRequest;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.TaskDto;
import com.sybanh.task_management_api.demo_task_management_api.enums.TaskStatus;

public interface TaskService {

    TaskDto getTaskById(Long id);

    List<TaskDto> getTasksByUserId(Long userId);

    List<TaskDto> getTasks(Long userId);

    TaskDto createTask(TaskCreationDto taskCreationDto);

    TaskDto updateStatus(Long taskId, TaskStatus status);

    TaskDto updateTaskById(Long id, UpdateTaskRequest updateTaskRequest);

    void deleteTaskById(Long id);

}
