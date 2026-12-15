package com.hung.taskapi.service;

import com.hung.taskapi.dto.TaskRequest;
import com.hung.taskapi.dto.TaskResponse;
import com.hung.taskapi.exception.TaskNotFoundException;
import com.hung.taskapi.model.Task;
import com.hung.taskapi.model.TaskStatus;
import com.hung.taskapi.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public List<TaskResponse> findAll(TaskStatus status, String keyword) {
        List<Task> tasks;
        if (status != null) {
            tasks = repository.findByStatusOrderByCreatedAtDesc(status);
        } else if (keyword != null && !keyword.isBlank()) {
            tasks = repository.findByTitleContainingIgnoreCaseOrderByCreatedAtDesc(keyword);
        } else {
            tasks = repository.findAll();
        }
        return tasks.stream().map(TaskResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public TaskResponse findById(Long id) {
        return TaskResponse.from(getOrThrow(id));
    }

    public TaskResponse create(TaskRequest request) {
        Task task = new Task();
        apply(request, task);
        return TaskResponse.from(repository.save(task));
    }

    public TaskResponse update(Long id, TaskRequest request) {
        Task task = getOrThrow(id);
        apply(request, task);
        return TaskResponse.from(repository.save(task));
    }

    public void delete(Long id) {
        repository.delete(getOrThrow(id));
    }

    private Task getOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    private void apply(TaskRequest request, Task task) {
        task.setTitle(request.title());
        task.setDescription(request.description());
        if (request.status() != null) task.setStatus(request.status());
    }
}
