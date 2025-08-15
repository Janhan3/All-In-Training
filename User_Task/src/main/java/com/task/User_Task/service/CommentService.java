package com.task.User_Task.service;

import com.task.User_Task.entity.Comment;
import com.task.User_Task.entity.Task;

import java.util.List;
import java.util.Optional;

public interface CommentService {

    // Save operation
    Comment saveComment(Comment comment);

    // Read operation
    List<Comment> fetchCommentList();

    List<Comment> findAllCommentsByTaskId(Long taskId);

    // Update operation
    Comment updateComment(Comment comment,
                    Long comment_id);

    // Delete operation
    void deleteCommentById(Long comment_id);
}