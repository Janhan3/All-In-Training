package com.task.User_Task.controller;

import com.task.User_Task.entity.Comment;
import com.task.User_Task.entity.Task;
import com.task.User_Task.entity.User;
import com.task.User_Task.service.impl.EmailServiceImpl;
import com.task.User_Task.service.impl.UserServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

   // localhost:8080/api/v1/user/save

    // yanlış burada userservice constructor injection olmalıydı

    private final EmailServiceImpl emailService;
    private final UserServiceImpl userService;
    private final JavaMailSender mailSender;

    public UserController(EmailServiceImpl emailService, UserServiceImpl userService, JavaMailSender mailSender) {
        this.emailService = emailService;
        this.userService = userService;
        this.mailSender = mailSender;
    }

    @GetMapping("/{user_id}")
    public ResponseEntity<User> getUserById(@PathVariable("user_id") Long userId) {
        return userService
                .findUserById(userId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/save")
    public ResponseEntity<User>create(@RequestBody User user) {
        User savedUser = userService.saveUser(user);
        return  new ResponseEntity<>(savedUser,HttpStatus.CREATED);
    }

    @GetMapping("/{user_id}/tasks")
    public ResponseEntity<List<Task>> getUserTasks(@PathVariable("user_id") Long user_id) {
        return userService.findUserById(user_id)
                .map(User::getTask)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


}
