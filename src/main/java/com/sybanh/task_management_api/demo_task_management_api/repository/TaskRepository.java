package com.sybanh.task_management_api.demo_task_management_api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sybanh.task_management_api.demo_task_management_api.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    Optional<List<Task>> findByUserId(Long userId);
}
