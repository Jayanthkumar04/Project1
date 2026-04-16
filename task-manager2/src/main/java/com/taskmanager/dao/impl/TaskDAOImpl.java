package com.taskmanager.dao.impl;

import com.taskmanager.dao.TaskDAO;
import com.taskmanager.entity.Task;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskDAOImpl implements TaskDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public void save(Task task) {
        sessionFactory.getCurrentSession().saveOrUpdate(task);
    }

    public List<Task> getAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Task", Task.class).list();
    }

    public Task getById(Long id) {
        return sessionFactory.getCurrentSession().get(Task.class, id);
    }

    public void delete(Long id) {
        Task task = getById(id);
        if (task != null) {
            sessionFactory.getCurrentSession().delete(task);
        }
    }
}
