package com.wyh.myrpcspringbootstarter.bootstrap;

import com.wyh.myrpc.RpcApplication;
import com.wyh.myrpc.Serializer.RegistryFactory;
import com.wyh.myrpc.config.RegistryConfig;
import com.wyh.myrpc.config.RpcConfig;
import com.wyh.myrpc.model.ServiceMetaInfo;
import com.wyh.myrpc.registry.LocalRegistry;
import com.wyh.myrpc.registry.Registry;
import com.wyh.myrpcspringbootstarter.annotation.RpcService;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

public class RpcProviderBootstrap implements BeanPostProcessor {
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        Class<?> beanClass = bean.getClass();
        RpcService rpcService = beanClass.getAnnotation(RpcService.class);
        if (rpcService != null){
            Class<?> interfaceClass = rpcService.interfaceClass();
            if (interfaceClass == void.class){
                interfaceClass = beanClass.getInterfaces()[0];
            }
            String serviceName = interfaceClass.getName();
            String ServiceVersion = rpcService.ServiceVersion();

            // 本地注册
            LocalRegistry.register(serviceName, beanClass);

            // 注册服务到注册中心
            final RpcConfig rpcConfig = RpcApplication.getRpcConfig();

            RegistryConfig registryConfig = rpcConfig.getRegistryConfig();
            Registry registry = RegistryFactory.getInstance(registryConfig.getRegistry());
            ServiceMetaInfo serviceMetaInfo = new ServiceMetaInfo();
            serviceMetaInfo.setServiceName(serviceName);
            serviceMetaInfo.setServiceVersion(ServiceVersion);
            serviceMetaInfo.setServiceHost(rpcConfig.getServerHost());
            serviceMetaInfo.setServicePort(rpcConfig.getServerPort());
            try {
                registry.register(serviceMetaInfo);
            } catch (Exception e) {
                throw new RuntimeException(serviceName+"注册失败",e);
            }
        }
        return BeanPostProcessor.super.postProcessBeforeInitialization(bean, beanName);
    }
}