package com.example.springboot_project.service;

import com.example.springboot_project.bean.UserConfig;

public class UserService {

    UserConfig userConfig;

    public UserService(UserConfig userConfig) {
        this.userConfig = userConfig;
    }
}
