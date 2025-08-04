package com.wyh.examplespringbootconsumer;

import com.wyh.commom.example.model.User;
import com.wyh.commom.example.service.UserService;
import com.wyh.myrpcspringbootstarter.annotation.RpcReference;
import org.springframework.stereotype.Service;

@Service
public class ExampleServiceImpl {

    /**
     * 使用 Rpc 框架注入
     */
    @RpcReference
    private UserService userService;

    /**
     * 测试方法
     */
    public void test() {
        User user = new User();
        user.setName("wyh");
        User resultUser = userService.getUser(user);
        System.out.println(resultUser.getName());
    }

}
