package com.sybanh.task_management_api.demo_task_management_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sybanh.task_management_api.demo_task_management_api.entity.Schedules;

public interface ScheduleRepository extends JpaRepository<Schedules, Long> {

}
