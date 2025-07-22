package com.wyh.example.comsumer;

import com.wyh.commom.example.model.User;
import com.wyh.commom.example.service.UserService;
import com.wyh.myrpc.Proxy.ServiceProxyFactory;
import com.wyh.myrpc.RpcApplication;
import com.wyh.myrpc.config.RpcConfig;

public class ConsumerExample {
    public static void main(String[] args) throws InterruptedException {
        UserService userProxy = ServiceProxyFactory.getProxy(UserService.class);
        User user = new User();
        user.setName("wyh");
        User newUser = userProxy.getUser(user);
        if (newUser != null) {
            System.out.println(newUser.getName());
        }else {
            System.out.println("user == null");
        }
//        long number = userProxy.getNumber();
//        System.out.println(number);

    }
}
