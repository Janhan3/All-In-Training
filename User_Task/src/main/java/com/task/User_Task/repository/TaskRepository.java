package com.task.User_Task.repository;
import com.task.User_Task.entity.Comment;
import com.task.User_Task.entity.Task;
import com.task.User_Task.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;


public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findAllByUserId(Long userId);

    @Query("SELECT t FROM Task t WHERE t.category.id = :category_id")
    List<Task> findAllTasksByCategoryId(@Param("category_id") Long category_id);

}