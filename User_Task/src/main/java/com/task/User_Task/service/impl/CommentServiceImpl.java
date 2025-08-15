package com.task.User_Task.service.impl;

import com.task.User_Task.entity.Category;
import com.task.User_Task.entity.Comment;
import com.task.User_Task.repository.CommentRepository;
import com.task.User_Task.service.CommentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;

    public CommentServiceImpl(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    @Override
    public Comment saveComment(Comment comment) {
        return commentRepository.save(comment);
    }



    public List<Comment> findAllCommentsByTaskId(Long taskId) {
        return commentRepository.findAllCommentsByTaskId(taskId);
    }

    @Override
    public List<Comment> fetchCommentList() {
        return commentRepository.findAll();
    }

    @Override
    public Comment updateComment(Comment comment, Long comment_id) {
        return null;
    }

    @Override
    public void deleteCommentById(Long comment_id) {

    }
}
