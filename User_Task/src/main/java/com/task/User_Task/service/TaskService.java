package com.task.User_Task.service;

import com.task.User_Task.entity.Comment;
import com.task.User_Task.entity.Task;
import com.task.User_Task.entity.User;

import java.util.List;
import java.util.Optional;

public interface TaskService {

    // Save operation
    Task saveTask(Task task);

    List<Task> findTasksByUserId(Long userId);

    Optional<Task> findTaskById(Long taskId);

    // Read operation
    List<Task> fetchTaskList();

    List<Task> findAllTasksByCategoryId(Long categoryId);


    // Update operation
    Task updateTask(Task task,
                    Long task_id);

    // Delete operation
    void deleteTaskById(Long task_id);
}