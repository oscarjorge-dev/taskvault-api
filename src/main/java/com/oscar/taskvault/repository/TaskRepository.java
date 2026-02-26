package com.oscar.taskvault.repository;

import com.oscar.taskvault.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}