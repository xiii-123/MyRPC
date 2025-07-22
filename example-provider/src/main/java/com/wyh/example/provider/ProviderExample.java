package com.wyh.example.provider;

import com.wyh.commom.example.service.UserService;
import com.wyh.myrpc.RpcApplication;
import com.wyh.myrpc.Serializer.RegistryFactory;
import com.wyh.myrpc.config.RegistryConfig;
import com.wyh.myrpc.config.RpcConfig;
import com.wyh.myrpc.model.ServiceMetaInfo;
import com.wyh.myrpc.registry.LocalRegistry;
import com.wyh.myrpc.registry.Registry;
import com.wyh.myrpc.server.VertxHttpServer;
import com.wyh.myrpc.server.tpc.VertxTcpServer;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ProviderExample {
    public static void main(String[] args) {
        // RPC框架初始化
        RpcApplication.init();

        // 注册服务
        String serviceName = UserService.class.getName();
        LocalRegistry.register(serviceName, UserServiceImpl.class);

        // 注册服务到注册中心
        RpcConfig rpcConfig = RpcApplication.getRpcConfig();
        RegistryConfig registryConfig = rpcConfig.getRegistryConfig();
        Registry registry = RegistryFactory.getInstance(registryConfig.getRegistry());
        ServiceMetaInfo serviceMetaInfo = new ServiceMetaInfo();
        serviceMetaInfo.setServiceName(serviceName);
        serviceMetaInfo.setServiceHost(rpcConfig.getServerHost());
        serviceMetaInfo.setServicePort(rpcConfig.getServerPort());
        try {
            registry.register(serviceMetaInfo);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // 启动TCP服务
        VertxTcpServer httpServer = new VertxTcpServer();
        httpServer.doStart(rpcConfig.getServerPort());
    }
}
