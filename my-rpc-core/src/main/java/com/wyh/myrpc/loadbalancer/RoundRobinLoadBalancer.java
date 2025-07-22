package com.wyh.myrpc.loadbalancer;

import cn.hutool.core.collection.CollUtil;
import com.wyh.myrpc.model.ServiceMetaInfo;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class RoundRobinLoadBalancer implements LoadBalancer{

    private final AtomicInteger currentIdx = new AtomicInteger(0);
    @Override
    public ServiceMetaInfo select(Map<String, Object> requestParams, List<ServiceMetaInfo> serviceMetaInfoList) {
        int size = serviceMetaInfoList.size();
        if (size == 0){
            return null;
        } else if (size == 1){
            return serviceMetaInfoList.get(0);
        }

        int idx = currentIdx.getAndIncrement() % size;
        return serviceMetaInfoList.get(idx);
    }
}
