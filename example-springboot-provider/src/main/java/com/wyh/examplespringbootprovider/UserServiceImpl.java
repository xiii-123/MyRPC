package com.wyh.examplespringbootprovider;

import com.wyh.commom.example.model.User;
import com.wyh.commom.example.service.UserService;
import com.wyh.myrpcspringbootstarter.annotation.RpcService;
import org.springframework.stereotype.Service;

@Service
@RpcService
public class UserServiceImpl implements UserService {
    @Override
    public User getUser(User user) {
        System.out.println("用户名"+user.getName());
        return user;
    }
}
