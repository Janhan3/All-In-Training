package com.task.User_Task.service.impl;

import com.task.User_Task.entity.Comment;
import com.task.User_Task.entity.Task;
import com.task.User_Task.entity.User;
import com.task.User_Task.repository.TaskRepository;
import com.task.User_Task.service.TaskService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public Optional<Task> findTaskById(Long taskId) {
        return taskRepository.findById(taskId);
    }

    @Override
    public List<Task> fetchTaskList() {
        return taskRepository.findAll();
    }

    @Override
    public List<Task> findTasksByUserId(Long userId) {
        return taskRepository.findAllByUserId(userId);
    }

    @Override
    public List<Task> findAllTasksByCategoryId(Long categoryId) {
        return taskRepository.findAllTasksByCategoryId(categoryId);
    }


    @Override
    public Task updateTask(Task task, Long task_id) {
        return null;
    }

    @Override
    public void deleteTaskById(Long task_id) {

    }
}
