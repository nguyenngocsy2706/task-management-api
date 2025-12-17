package com.sybanh.task_management_api.demo_task_management_api.dtos.request.schedule;

import java.time.LocalDateTime;

import com.sybanh.task_management_api.demo_task_management_api.enums.RecurrenceType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ScheduleRequest {
    @NotBlank(message = "Tiêu đề không được để trống")
    private String title;

    @NotNull(message = "Thời gian bắt đầu không được để trống")
    private LocalDateTime startTime;

    @NotNull(message = "Thời gian kết thúc không được để trống")
    private LocalDateTime endTime;

    @NotNull(message = "Trạng thái không được để trống")
    private RecurrenceType recurrence;

    private Long taskId;
    private Long userId;
}