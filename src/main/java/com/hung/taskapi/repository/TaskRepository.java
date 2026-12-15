package com.hung.taskapi.repository;

import com.hung.taskapi.model.Task;
import com.hung.taskapi.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatusOrderByCreatedAtDesc(TaskStatus status);
    List<Task> findByTitleContainingIgnoreCaseOrderByCreatedAtDesc(String keyword);
}
