package com.wyh.myrpc.fault.tolerant;

import com.wyh.myrpc.model.RpcResponse;

import java.util.Map;

public interface TolerantStrategy {
    RpcResponse doTolerant(Map<String, Object> context, Exception e);
}
