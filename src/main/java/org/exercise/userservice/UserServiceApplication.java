package org.exercise.userservice;

import org.exercise.userservice.Service.UserService;
import org.exercise.userservice.dto.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class UserServiceApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(UserServiceApplication.class, args);
        var userService = context.getBean(UserService.class);
        userService.registerUser(new User(1L, "abulhasnatahmad12@gmail.com", "123456", "Abul; Hasnat Ahmad"));
        userService.registerUser(new User(2L, "khizerabid.com", "123456", "Khizer Abid"));
    }
}