package com.taskmanager.service;

import com.taskmanager.entity.Task;
import java.util.List;

public interface TaskService {
    void save(Task task);
    List<Task> getAll();
    Task getById(Long id);
    void delete(Long id);
}
