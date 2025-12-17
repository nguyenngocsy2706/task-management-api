package com.sybanh.task_management_api.demo_task_management_api.service;

import java.util.List;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.schedule.ScheduleRequest;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.ScheduleResponse;

public interface ScheduleService {

    public ScheduleResponse createSchedule(ScheduleRequest scheduleRequest);

    public ScheduleResponse updateSchedule(Long scheduleId, ScheduleRequest scheduleRequest);

    public List<ScheduleResponse> getScheduleSByUserId(Long userId);

    public void deleteScheduleById(Long scheduleId);
}
