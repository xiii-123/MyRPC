package com.wyh.myrpc.config;

import com.wyh.myrpc.Serializer.SerializerKeys;
import com.wyh.myrpc.fault.retry.RetryStrategyKeys;
import com.wyh.myrpc.fault.tolerant.TolerantStrategyKeys;
import com.wyh.myrpc.loadbalancer.LoadBalancerKeys;
import lombok.Data;

@Data
public class RpcConfig {
    private boolean mock = false;

    private String name;

    private String version;

    private String serverHost;

    private Integer serverPort;

    private String serializer = SerializerKeys.JDK;

    private RegistryConfig registryConfig = new RegistryConfig();

    private String loadBalancer = LoadBalancerKeys.RANDOM;

    private String retryStrategy = RetryStrategyKeys.NO;

    private String tolerantStrategy = TolerantStrategyKeys.FAIL_SAFE;
}
