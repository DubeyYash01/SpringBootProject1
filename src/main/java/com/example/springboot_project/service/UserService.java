package com.example.springboot_project.service;

import org.springframework.stereotype.Service;

import com.example.springboot_project.bean.UserConfig;

@Service
public class UserService {

    UserConfig userConfig;

    public UserService(UserConfig userConfig) {
        this.userConfig = userConfig;
    }

    public void printUserName() {
        System.out.println("The configured user name is: " + userConfig.getName());
    }
}
