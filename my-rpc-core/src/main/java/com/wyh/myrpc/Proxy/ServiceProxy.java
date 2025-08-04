package com.wyh.myrpc.Proxy;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.http.HttpResponse;
import com.wyh.myrpc.RpcApplication;
import com.wyh.myrpc.Serializer.RegistryFactory;
import com.wyh.myrpc.Serializer.Serializer;
import com.wyh.myrpc.Serializer.SerializerFactory;
import com.wyh.myrpc.config.RpcConfig;
import com.wyh.myrpc.constant.RpcConstant;
import com.wyh.myrpc.fault.retry.RetryStrategy;
import com.wyh.myrpc.fault.retry.RetryStrategyFactory;
import com.wyh.myrpc.fault.tolerant.TolerantStrategy;
import com.wyh.myrpc.fault.tolerant.TolerantStrategyFactory;
import com.wyh.myrpc.loadbalancer.LoadBalancer;
import com.wyh.myrpc.loadbalancer.LoadBalancerFactory;
import com.wyh.myrpc.model.RpcRequest;

import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import cn.hutool.http.HttpRequest;
import com.wyh.myrpc.model.RpcResponse;
import com.wyh.myrpc.model.ServiceMetaInfo;
import com.wyh.myrpc.protocol.*;
import com.wyh.myrpc.registry.Registry;
import com.wyh.myrpc.server.tpc.VertxTcpClient;
import io.vertx.core.Vertx;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.net.NetClient;

public class ServiceProxy implements InvocationHandler {
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        // 指定序列化器
        final Serializer serializer = SerializerFactory.getInstance(RpcApplication.getRpcConfig().getSerializer());

        String serviceName = method.getDeclaringClass().getName();
        RpcRequest rpcRequest = RpcRequest.builder()
                .serviceName(method.getDeclaringClass().getName())
                .methodName(method.getName())
                .parameterTypes(method.getParameterTypes())
                .args(args)
                .build();

        try {
            // 从注册中心获取服务者的地址
            RpcConfig rpcConfig = RpcApplication.getRpcConfig();
            Registry registry = RegistryFactory.getInstance(rpcConfig.getRegistryConfig().getRegistry());
            ServiceMetaInfo serviceMetaInfo = new ServiceMetaInfo();
            serviceMetaInfo.setServiceName(serviceName);
            serviceMetaInfo.setServiceVersion(RpcConstant.DEFAULT_SERVICE_VERSION);
            List<ServiceMetaInfo> serviceMetaInfoList = registry.serviceDiscovery(serviceMetaInfo.getServiceKey());
            if (CollUtil.isEmpty(serviceMetaInfoList)){
                throw new RuntimeException("未发现服务");
            }
            // 负载均衡
            LoadBalancer loadBalancer = LoadBalancerFactory.getInstance(rpcConfig.getLoadBalancer());
            Map<String, Object> requestParams = new HashMap<>();
            requestParams.put("methodName", method.getName());
            ServiceMetaInfo selectedServiceMetaInfo = loadBalancer.select(requestParams, serviceMetaInfoList);

            // 使用重试机制发送RPC请求
            RpcResponse response;
            try {
                RetryStrategy retryStrategy = RetryStrategyFactory.getInstance(rpcConfig.getRetryStrategy());
                response = retryStrategy.doRetry(() ->
                        VertxTcpClient.doRequest(rpcRequest, selectedServiceMetaInfo)
                );
            } catch (Exception e) {
                TolerantStrategy tolerantStrategyFactory = TolerantStrategyFactory.getInstance(rpcConfig.getTolerantStrategy());
                response = tolerantStrategyFactory.doTolerant(null, e);
            }

            return response.getData();
        } catch (Exception e){
            e.printStackTrace();
        }

        return null;
    }
}
