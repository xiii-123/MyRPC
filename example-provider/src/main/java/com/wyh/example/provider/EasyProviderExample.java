package com.wyh.example.provider;

import com.wyh.commom.example.service.UserService;
import com.wyh.myrpc.registry.LocalRegistry;
import com.wyh.myrpc.server.HttpServer;
import com.wyh.myrpc.server.VertxHttpServer;

public class EasyProviderExample {
    public static void main(String[] args) {
        // 注册服务
        LocalRegistry.register(UserService.class.getName(), UserServiceImpl.class);
        // 提供服务
        HttpServer httpServer = new VertxHttpServer();
        httpServer.doStart(8080);
    }
}
