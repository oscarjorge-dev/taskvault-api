package com.oscar.taskvault.service;

import com.oscar.taskvault.dto.TaskCreateRequest;
import com.oscar.taskvault.dto.TaskResponse;
import com.oscar.taskvault.entity.Task;
import com.oscar.taskvault.exception.NotFoundException;
import com.oscar.taskvault.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public Page<TaskResponse> list(Pageable pageable) {
        return repo.findAll(pageable).map(this::toResponse);
    }

    public TaskResponse getById(Long id) {
        return toResponse(findOrThrow(id));
    }

    public TaskResponse create(TaskCreateRequest req) {
        Task task = new Task();
        task.setTitle(req.title());
        task.setDescription(req.description());
        task.setDone(false);
        return toResponse(repo.save(task));
    }

    public TaskResponse markDone(Long id) {
        Task task = findOrThrow(id);
        task.setDone(true);
        return toResponse(repo.save(task));
    }

    public void delete(Long id) {
        Task task = findOrThrow(id);
        repo.delete(task);
    }

    private Task findOrThrow(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Task " + id + " não existe"));
    }
    private TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.isDone(),
                task.getCreatedAt()
        );
    }
}