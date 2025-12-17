package com.sybanh.task_management_api.demo_task_management_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sybanh.task_management_api.demo_task_management_api.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findByOwnerId(Long ownerId);

}
