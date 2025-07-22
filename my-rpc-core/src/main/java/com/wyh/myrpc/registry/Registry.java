package com.wyh.myrpc.registry;

import com.wyh.myrpc.config.RegistryConfig;
import com.wyh.myrpc.model.ServiceMetaInfo;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface Registry {

    void init(RegistryConfig registryConfig);

    void register(ServiceMetaInfo serviceMetaInfo) throws Exception;

    void unRegister(ServiceMetaInfo serviceMetaInfo) throws Exception;

    public List<ServiceMetaInfo> serviceDiscovery(String serviceKey) throws Exception;

    void destroy();

    void heartbeat();

    void watch(String serviceNodeKye);
}
