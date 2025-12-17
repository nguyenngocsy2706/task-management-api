package com.sybanh.task_management_api.demo_task_management_api.mapper;

import org.mapstruct.Mapper;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.schedule.ScheduleRequest;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.ScheduleResponse;
import com.sybanh.task_management_api.demo_task_management_api.entity.Schedules;

@Mapper(componentModel = "spring")
public interface ScheduleMapper {

    public ScheduleResponse toScheduleResponse(Schedules schedule);

    public Schedules toScheduleEntity(ScheduleRequest scheduleRequest);
}
