package com.wyh.example.provider;

import com.wyh.commom.example.model.User;
import com.wyh.commom.example.service.UserService;

public class UserServiceImpl implements UserService {
    @Override
    public User getUser(User user) {
        System.out.println("用户名："+user.getName());
        return user;
    }

}
