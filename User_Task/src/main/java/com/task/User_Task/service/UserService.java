package com.task.User_Task.service;

import com.task.User_Task.entity.Task;
import com.task.User_Task.entity.User;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

public interface UserService {

    // Save operation
    User saveUser(User user);

    // Read operation
    List<User> fetchUserList();

    Optional<User> findUserById(Long userId);

    // Update operation
    User updateUser(User user,
                    Long user_id);

    // Delete operation
    void deleteUserById(Long user_id);
}
