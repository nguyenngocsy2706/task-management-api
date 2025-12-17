package com.sybanh.task_management_api.demo_task_management_api.mapper.impl;

import org.springframework.stereotype.Component;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.schedule.ScheduleRequest;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.ScheduleResponse;
import com.sybanh.task_management_api.demo_task_management_api.entity.Schedules;
import com.sybanh.task_management_api.demo_task_management_api.mapper.ScheduleMapper;

@Component
public class ScheduleMapperImpl implements ScheduleMapper {

    @Override
    public ScheduleResponse toScheduleResponse(Schedules schedule) {
        if (schedule == null)
            return null;
        ScheduleResponse scheduleResponse = new ScheduleResponse();
        scheduleResponse.setId(schedule.getId());
        scheduleResponse.setTitle(schedule.getTitle());
        scheduleResponse.setStartTime(schedule.getStartTime());
        scheduleResponse.setEndTime(schedule.getEndTime());
        if (schedule.getUser() != null)
            scheduleResponse.setUserId((schedule.getUser().getId()));
        if (schedule.getTask() != null)
            scheduleResponse.setTaskId(schedule.getTask().getId());
        return scheduleResponse;
    }

    @Override
    public Schedules toScheduleEntity(ScheduleRequest scheduleRequest) {
        if (scheduleRequest == null) {
            return null;
        }
        Schedules schedule = new Schedules();
        schedule.setTitle(scheduleRequest.getTitle());
        schedule.setStartTime(scheduleRequest.getStartTime());
        schedule.setEndTime(scheduleRequest.getEndTime());
        schedule.setRecurrence(scheduleRequest.getRecurrence());
        return schedule;
    }

}
