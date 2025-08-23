package com.example.springboot_project.service;

import com.example.springboot_project.bean.UserConfig;

public class OrderService {

    // Add fields to hold the dependencies
    private final UserService userService;
    private final UserConfig userConfig;

    // A private constructor so only the factory method can create an instance
    private OrderService(UserService userService, UserConfig userConfig) {
        this.userService = userService;
        this.userConfig = userConfig;
    }

    // This is your static factory method
    public static OrderService createInstance(UserService userService, UserConfig userConfig) {
        // It must create and return a REAL instance of OrderService
        return new OrderService(userService, userConfig);
    }
}
