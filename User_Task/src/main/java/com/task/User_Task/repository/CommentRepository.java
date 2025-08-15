package com.task.User_Task.repository;
import com.task.User_Task.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    @Query("SELECT c FROM Comment c WHERE c.task.id = :task_id")
    List<Comment> findAllCommentsByTaskId(@Param("task_id") Long task_id);



}
