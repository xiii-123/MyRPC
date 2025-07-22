package com.wyh.example.comsumer;

import com.wyh.commom.example.model.User;
import com.wyh.commom.example.service.UserService;
import com.wyh.myrpc.Proxy.ServiceProxyFactory;

public class EasyConsumerExample {
    public static void main(String[] args) {
        UserService userService = ServiceProxyFactory.getProxy(UserService.class);
        User user = new User();
        user.setName("wyh");
        User newUser = userService.getUser(user);
        if (newUser != null) {
            System.out.println(newUser.getName());
        }else {
            System.out.println("user == null");
        }
    }
}
