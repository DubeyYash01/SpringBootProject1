package com.example.springboot_project.config;
// In file: src/main/java/com/example/springboot_project/config/AppConfig.java

import com.example.springboot_project.bean.UserConfig;
import com.example.springboot_project.service.OrderService;
import com.example.springboot_project.service.UserService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public UserConfig userConfigBean() {
        UserConfig user = new UserConfig();
        user.setName("Yash");
        user.setClassName("DemoClass");
        return user;
    }

    // This is the new @Bean method that replaces the XML for OrderService
    @Bean
    public OrderService orderService(UserService userService, UserConfig userConfig) {
        // Call the static factory method to create the bean
        return OrderService.createInstance(userService, userConfig);
    }

}