package com.task.User_Task;
import com.task.User_Task.service.impl.UserServiceImpl;
import com.task.User_Task.util.AppConstant;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class UserTaskApplication{

	public static void main(String[] args) {
		SpringApplication.run(UserTaskApplication.class, args);
	}
	@GetMapping(path = "/main")
	public String hello(){
		return "hello";
	}

}

