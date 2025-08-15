package com.task.User_Task.repository;
import com.task.User_Task.entity.Task;
import com.task.User_Task.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query("SELECT u.task FROM User u WHERE u.id = :user_id")
    List<Task> findTasksByUserId(@Param("user_id") Long user_id);


}
