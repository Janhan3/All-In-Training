package com.task.User_Task.service.impl;

import com.task.User_Task.entity.User;
import com.task.User_Task.repository.UserRepository;
import com.task.User_Task.repository.TaskRepository;

import com.task.User_Task.service.UserService;
import com.task.User_Task.util.AppConstant;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final EmailServiceImpl emailService;

    public UserServiceImpl(UserRepository userRepository, EmailServiceImpl emailService) {
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    @Override
    @Transactional
    public User saveUser(User user) {
        emailService.sendEmail(user.getEmail(), AppConstant.emailTitle,AppConstant.emailMessages);
        return userRepository.save(user);
    }

    @Override
    public Optional<User> findUserById(Long userId) {
        return userRepository.findById(userId);
    }

    @Override
    public List<User> fetchUserList() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(User user, Long user_id) {
        return null;
    }

    @Override
    public void deleteUserById(Long user_id) {

    }
}
