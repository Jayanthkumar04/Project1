package com.taskmanager.dao;

import com.taskmanager.entity.Task;
import java.util.List;

public interface TaskDAO {
    void save(Task task);
    List<Task> getAll();
    Task getById(Long id);
    void delete(Long id);
}
