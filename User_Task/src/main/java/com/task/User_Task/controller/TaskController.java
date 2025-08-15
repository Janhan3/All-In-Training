package com.task.User_Task.controller;

import com.task.User_Task.DTO.CommentDTO;
import com.task.User_Task.DTO.TaskDTO;
import com.task.User_Task.entity.Comment;
import com.task.User_Task.entity.Task;
import com.task.User_Task.entity.User;
import com.task.User_Task.repository.TaskRepository;
import com.task.User_Task.service.impl.TaskServiceImpl;
import com.task.User_Task.service.impl.UserServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    private final UserServiceImpl userService;
    private final TaskServiceImpl taskService;

    public TaskController( UserServiceImpl userService, TaskServiceImpl taskService) {
        this.userService = userService;
        this.taskService = taskService;
    }

    @PostMapping("/{user_id}/create-task")
    public Task createTask(@PathVariable("user_id") Long userId, @RequestBody Task newTask) {
        User user = userService.findUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        newTask.setUser(user);
        return taskService.saveTask(newTask);
    }

    @GetMapping("/tasks")
    public List<Task> findAllTasks() {
        return taskService.fetchTaskList();
    }

    @DeleteMapping("/tasks/{task_id}/delete")
    public void deleteTask(@PathVariable Long taskId){
        taskService.deleteTaskById(taskId);
    }

    @PutMapping("/tasks/{task_id}/update")
    public Task update(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Task task = taskService.findTaskById(id).orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(body.get("title"));
        task.setDescription(body.get("description"));
        task.setCompleted(Boolean.parseBoolean(body.get("completed")));

        return taskService.saveTask(task);
    }

    @GetMapping("/users/{category_id}/tasks-by-category")
    public List<Task> getCategoryTasks(@PathVariable Long category_id) {
        return taskService.findAllTasksByCategoryId(category_id);
    }

}




