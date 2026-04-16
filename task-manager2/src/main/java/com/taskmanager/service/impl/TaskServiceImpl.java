package com.taskmanager.service.impl;

import com.taskmanager.dao.TaskDAO;
import com.taskmanager.entity.Task;
import com.taskmanager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskDAO taskDAO;

    public void save(Task task) {
        taskDAO.save(task);
    }

    public List<Task> getAll() {
        return taskDAO.getAll();
    }

    public Task getById(Long id) {
        return taskDAO.getById(id);
    }

    public void delete(Long id) {
        taskDAO.delete(id);
    }
}
