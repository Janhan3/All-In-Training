package com.task.User_Task.repository;
import com.task.User_Task.entity.Category;
import com.task.User_Task.entity.Comment;
import com.task.User_Task.entity.Task;
import com.task.User_Task.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
