package com.sybanh.task_management_api.demo_task_management_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sybanh.task_management_api.demo_task_management_api.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
