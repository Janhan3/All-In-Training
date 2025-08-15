package com.task.User_Task.controller;

import com.task.User_Task.DTO.CommentDTO;
import com.task.User_Task.DTO.TaskDTO;
import com.task.User_Task.entity.Comment;
import com.task.User_Task.entity.Task;
import com.task.User_Task.entity.User;

import com.task.User_Task.service.impl.CommentServiceImpl;
import com.task.User_Task.service.impl.TaskServiceImpl;
import com.task.User_Task.service.impl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/comment")
public class CommentController {

    private final CommentServiceImpl commentService;

    private final TaskServiceImpl taskService;

    public CommentController(CommentServiceImpl commentService, TaskServiceImpl taskService) {
        this.commentService = commentService;
        this.taskService = taskService;
    }


    @PostMapping("/users/{task_id}/add-comment")
    public Comment create(@PathVariable Long taskId, @RequestBody CommentDTO body) {
        Task task = taskService.findTaskById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        Comment newComment = new Comment();
        newComment.setText(body.getText());
        newComment.setTask(task);

        return commentService.saveComment(newComment);
    }
    @GetMapping("/users/{task_id}/comment")
    public List<Comment> getTaskComments(@PathVariable("task_id") Long taskId) {
        return commentService.findAllCommentsByTaskId(taskId);
    }
}