package com.sybanh.task_management_api.demo_task_management_api.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sybanh.task_management_api.demo_task_management_api.dtos.request.schedule.ScheduleRequest;
import com.sybanh.task_management_api.demo_task_management_api.dtos.response.ScheduleResponse;
import com.sybanh.task_management_api.demo_task_management_api.entity.Schedules;
import com.sybanh.task_management_api.demo_task_management_api.entity.Task;
import com.sybanh.task_management_api.demo_task_management_api.entity.User;
import com.sybanh.task_management_api.demo_task_management_api.exception.ResourceNotFoundException;
import com.sybanh.task_management_api.demo_task_management_api.mapper.ScheduleMapper;
import com.sybanh.task_management_api.demo_task_management_api.repository.ScheduleRepository;
import com.sybanh.task_management_api.demo_task_management_api.repository.TaskRepository;
import com.sybanh.task_management_api.demo_task_management_api.repository.UserRepository;
import com.sybanh.task_management_api.demo_task_management_api.service.ScheduleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final ScheduleMapper scheduleMapper;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    @Override
    public ScheduleResponse createSchedule(ScheduleRequest scheduleRequest) {
        if (scheduleRequest.getEndTime().isBefore(scheduleRequest.getStartTime())) {
            throw new IllegalArgumentException("End time cannot be before start time");
        }
        Schedules schedule = scheduleMapper.toScheduleEntity(scheduleRequest);
        User user = userRepository.findById(scheduleRequest.getUserId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("User not found with id: " + scheduleRequest.getUserId()));
        schedule.setUser(user);

        Task task = taskRepository.findById(scheduleRequest.getTaskId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Task not found with id: " + scheduleRequest.getTaskId()));
        schedule.setTask(task);

        schedule = scheduleRepository.save(schedule);
        return scheduleMapper.toScheduleResponse(schedule);
    }

    @Override
    public ScheduleResponse updateSchedule(Long scheduleId, ScheduleRequest scheduleRequest) {
        Schedules existingSchedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found with id: " + scheduleId));

        existingSchedule.setTitle(scheduleRequest.getTitle());
        existingSchedule.setStartTime(scheduleRequest.getStartTime());
        existingSchedule.setEndTime(scheduleRequest.getEndTime());

        User user = userRepository.findById(scheduleRequest.getUserId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("User not found with id: " + scheduleRequest.getUserId()));
        existingSchedule.setUser(user);

        Task task = taskRepository.findById(scheduleRequest.getTaskId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Task not found with id: " + scheduleRequest.getTaskId()));
        existingSchedule.setTask(task);

        Schedules updatedSchedule = scheduleRepository.save(existingSchedule);
        return scheduleMapper.toScheduleResponse(updatedSchedule);
    }

    @Override
    public List<ScheduleResponse> getScheduleSByUserId(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        List<Schedules> schedules = user.getSchedules();
        return schedules.stream()
                .map(scheduleMapper::toScheduleResponse)
                .toList();
    }

    @Override
    public void deleteScheduleById(Long scheduleId) {
        scheduleRepository.deleteById(scheduleId);
    }

}
