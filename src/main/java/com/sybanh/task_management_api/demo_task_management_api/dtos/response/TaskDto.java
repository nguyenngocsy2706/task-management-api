package com.sybanh.task_management_api.demo_task_management_api.dtos.response;

import java.time.LocalDate;

import com.sybanh.task_management_api.demo_task_management_api.enums.Priority;
import com.sybanh.task_management_api.demo_task_management_api.enums.TaskStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TaskDto {
    private Long id;
    private String title;
    private String description;
    private LocalDate deadline;
    private Priority priority;
    private TaskStatus status;
    private Long userId;
    private Long categoryId;
}
