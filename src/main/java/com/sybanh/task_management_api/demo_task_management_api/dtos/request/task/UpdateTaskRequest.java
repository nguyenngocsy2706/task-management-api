package com.sybanh.task_management_api.demo_task_management_api.dtos.request.task;

import java.time.LocalDate;

import com.sybanh.task_management_api.demo_task_management_api.enums.Priority;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateTaskRequest {

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(max = 100, message = "Tiêu đề phải ít hơn 100 ký tự")
    private String title;
    @Size(max = 500, message = "Mô tả phải ít hơn 500 ký tự")
    private String description;
    @NotNull(message = "Độ ưu tiên (Priority) không được để trống")
    private Priority priority;
    @FutureOrPresent(message = "Hạn chót phải là hôm nay hoặc tương lai")
    private LocalDate deadline;
    private Long userId;
    private Long categoryId;
}
