package com.sybanh.task_management_api.demo_task_management_api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.task.TaskCreationDto;
import com.sybanh.task_management_api.demo_task_management_api.dtos.request.task.UpdateTaskRequest;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.TaskDto;
import com.sybanh.task_management_api.demo_task_management_api.entity.Task;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    TaskMapper INSTANCE = Mappers.getMapper(TaskMapper.class);

    @Mapping(source = "id", target = "id")
    Task toTaskEntity(TaskCreationDto taskRequest);

    TaskDto toTaskDto(Task task);

    void updateTaskFromRequest(Task task, UpdateTaskRequest updateTaskRequest);
}
