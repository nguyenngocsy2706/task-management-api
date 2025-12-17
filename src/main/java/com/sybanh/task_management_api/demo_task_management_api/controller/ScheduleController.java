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

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.schedule.ScheduleRequest;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.ApiResponse;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.ScheduleResponse;
import com.sybanh.task_management_api.demo_task_management_api.service.ScheduleService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/schedules")
public class ScheduleController {

    private final ScheduleService scheduleService;

    @GetMapping("/{userId}")
    public ApiResponse<List<ScheduleResponse>> getSchedule(@PathVariable Long userId) {
        List<ScheduleResponse> scheduleResponse = scheduleService.getScheduleSByUserId(userId);
        return ApiResponse.<List<ScheduleResponse>>builder()
                .code(HttpStatus.OK.value())
                .message("Schedule fetched successfully.")
                .result(scheduleResponse)
                .build();
    }

    @PostMapping
    public ApiResponse<ScheduleResponse> createSchedule(@Valid @RequestBody ScheduleRequest scheduleRequest) {
        ScheduleResponse scheduleResponse = scheduleService.createSchedule(scheduleRequest);
        return ApiResponse.<ScheduleResponse>builder()
                .code(HttpStatus.CREATED.value()) // 201
                .message("Schedule created successfully.")
                .result(scheduleResponse)
                .build();
    }

    @PutMapping("/{scheduleId}")
    public ApiResponse<ScheduleResponse> updateSchedule(
            @PathVariable Long scheduleId,
            @Valid @RequestBody ScheduleRequest scheduleRequest) {
        ScheduleResponse scheduleResponse = scheduleService.updateSchedule(scheduleId, scheduleRequest);
        return ApiResponse.<ScheduleResponse>builder()
                .code(HttpStatus.OK.value())
                .message("Schedule updated successfully.")
                .result(scheduleResponse)
                .build();
    }

    @DeleteMapping("/{scheduleId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ApiResponse<Void> deleteScheduleById(@PathVariable Long scheduleId) {
        scheduleService.deleteScheduleById(scheduleId);
        return ApiResponse.<Void>builder()
                .code(HttpStatus.NO_CONTENT.value()) // 204
                .message("Schedule deleted successfully.")
                .build();
    }
}
