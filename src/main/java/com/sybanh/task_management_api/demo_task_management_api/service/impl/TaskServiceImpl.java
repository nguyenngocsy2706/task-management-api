package com.sybanh.task_management_api.demo_task_management_api.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.task.TaskCreationDto;
import com.sybanh.task_management_api.demo_task_management_api.dtos.request.task.UpdateTaskRequest;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.TaskDto;
import com.sybanh.task_management_api.demo_task_management_api.entity.Category;
import com.sybanh.task_management_api.demo_task_management_api.entity.Task;
import com.sybanh.task_management_api.demo_task_management_api.entity.User;
import com.sybanh.task_management_api.demo_task_management_api.enums.TaskStatus;
import com.sybanh.task_management_api.demo_task_management_api.exception.ResourceNotFoundException;
import com.sybanh.task_management_api.demo_task_management_api.mapper.TaskMapper;
import com.sybanh.task_management_api.demo_task_management_api.repository.CategoryRepository;
import com.sybanh.task_management_api.demo_task_management_api.repository.TaskRepository;
import com.sybanh.task_management_api.demo_task_management_api.repository.UserRepository;
import com.sybanh.task_management_api.demo_task_management_api.service.TaskService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public TaskDto getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        return taskMapper.toTaskDto(task);
    }

    @Override
    public List<TaskDto> getTasksByUserId(Long userId) {
        List<Task> tasks = taskRepository.findByUserId(userId).orElseThrow(
                () -> new ResourceNotFoundException("Task not found with userId: " + userId));
        return tasks.stream()
                .map(task -> taskMapper.toTaskDto(task))
                .toList();
    }

    @Override
    public List<TaskDto> getTasks(Long userId) {
        List<Task> tasks = taskRepository.findByUserId(userId)
                .orElse(List.of());
        return tasks
                .stream()
                .map(task -> taskMapper.toTaskDto(task))
                .toList();
    }

    @Override
    public TaskDto createTask(TaskCreationDto taskCreationDto) {
        Task task = taskMapper.toTaskEntity(taskCreationDto);
        User creator = userRepository.findById(taskCreationDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        task.setUser(creator);

        if (taskCreationDto.getCategoryId() != null) {
            Category category = categoryRepository.findById(taskCreationDto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
            task.setCategory(category);
        }

        return taskMapper.toTaskDto(taskRepository.save(task));
    }

    @Override
    public TaskDto updateStatus(Long taskId, TaskStatus status) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        task.setStatus(status);
        return taskMapper.toTaskDto(taskRepository.save(task));
    }

    @Override
    public TaskDto updateTaskById(Long id, UpdateTaskRequest updateTaskRequest) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        taskMapper.updateTaskFromRequest(task, updateTaskRequest);
        return taskMapper.toTaskDto(taskRepository.save(task));
    }

    @Override
    public void deleteTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        taskRepository.delete(task);
    }
}
