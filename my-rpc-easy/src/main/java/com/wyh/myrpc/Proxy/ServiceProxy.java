package com.wyh.myrpc.Proxy;

import cn.hutool.http.HttpResponse;
import com.wyh.myrpc.Serializer.JdkSerializer;
import com.wyh.myrpc.Serializer.Serializer;
import com.wyh.myrpc.model.RpcRequest;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import cn.hutool.http.HttpRequest;
import com.wyh.myrpc.model.RpcResponse;
public class ServiceProxy implements InvocationHandler {
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        Serializer serializer = new JdkSerializer();

        RpcRequest rpcRequest = RpcRequest.builder()
                .serviceName(method.getDeclaringClass().getName())
                .methodName(method.getName())
                .parameterTypes(method.getParameterTypes())
                .args(args)
                .build();

        try {
            byte[] bytes = serializer.serialize(rpcRequest);
            try(HttpResponse response = HttpRequest.post("http://localhost:8080")
                        .body(bytes)
                        .execute()) {
                byte[] result = response.bodyBytes();
                RpcResponse rpcResponse = serializer.deserialize(result, RpcResponse.class);
                return rpcResponse.getData();
            }
        } catch (Exception e){
            e.printStackTrace();
        }

        return null;
    }
}
