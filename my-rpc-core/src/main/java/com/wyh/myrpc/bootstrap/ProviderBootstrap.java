package com.wyh.myrpc.bootstrap;

import com.wyh.myrpc.RpcApplication;
import com.wyh.myrpc.Serializer.RegistryFactory;
import com.wyh.myrpc.config.RegistryConfig;
import com.wyh.myrpc.config.RpcConfig;
import com.wyh.myrpc.model.ServiceMetaInfo;
import com.wyh.myrpc.model.ServiceRegisterInfo;
import com.wyh.myrpc.registry.LocalRegistry;
import com.wyh.myrpc.registry.Registry;
import com.wyh.myrpc.server.tpc.VertxTcpServer;

import java.util.List;

public class ProviderBootstrap {
    public static void init(List<ServiceRegisterInfo<?>> serviceRegisterInfoList){
        // RPC框架初始化
        RpcApplication.init();

        final RpcConfig rpcConfig = RpcApplication.getRpcConfig();

        for (ServiceRegisterInfo<?> serviceRegisterInfo : serviceRegisterInfoList){
            // 注册服务
            String serviceName = serviceRegisterInfo.getServiceName();
            LocalRegistry.register(serviceName, serviceRegisterInfo.getImplClass());

            // 注册服务到注册中心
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
        }

        // 启动TCP服务
        VertxTcpServer httpServer = new VertxTcpServer();
        httpServer.doStart(rpcConfig.getServerPort());
    }
}
