package com.wyh.myrpc;

import com.wyh.myrpc.Serializer.RegistryFactory;
import com.wyh.myrpc.config.RegistryConfig;
import com.wyh.myrpc.config.RpcConfig;
import com.wyh.myrpc.constant.RpcConstant;
import com.wyh.myrpc.registry.Registry;
import com.wyh.myrpc.utils.ConfigUtils;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RpcApplication {
    private static volatile RpcConfig rpcConfig;

    public static void init(RpcConfig newRpcConfig){
        rpcConfig = newRpcConfig;
        log.info("rpc init: {}", newRpcConfig.toString());
        RegistryConfig registryConfig = rpcConfig.getRegistryConfig();
        Registry registry = RegistryFactory.getInstance(registryConfig.getRegistry());
        registry.init(registryConfig);
        log.info("registry init: {}", registryConfig);

        Runtime.getRuntime().addShutdownHook(new Thread(registry::destroy));
    }

    public static void init(){
        RpcConfig newRpcConfig;
        try{
            newRpcConfig = ConfigUtils.loadConfig(RpcConfig.class, RpcConstant.DEFAULT_CONFIG_PREFIX);
        } catch (Exception e){
            newRpcConfig = new RpcConfig();
        }
        init(newRpcConfig);
    }

    public static RpcConfig getRpcConfig(){
        if (rpcConfig == null) {
            synchronized (RpcApplication.class){
                if (rpcConfig == null) {
                    init();
                }
            }
        }
        return rpcConfig;
    }
}
