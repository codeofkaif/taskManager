package com.taskManager.taskManagerAPI.repository;

import com.taskManager.taskManagerAPI.entity.task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<task, Long> {
}
