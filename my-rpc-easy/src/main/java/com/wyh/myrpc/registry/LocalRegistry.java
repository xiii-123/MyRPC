package com.wyh.myrpc.registry;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/*
*本地注册中心
*/
public class LocalRegistry {
    /*
    * HashMap 存储服务名称和接口实现类
    * */
    private static final Map<String, Class<?>> map = new ConcurrentHashMap<>();

    /*
    * 注册服务
    * */
    public static void register(String interfaceName, Class<?> implClass) {
        map.put(interfaceName, implClass);
    }

    /*
    * 获取服务
    * */
    public static Class<?> get(String interfaceName) {
        return map.get(interfaceName);
    }

    /*
    * 删除服务
    * */
    public static void remove(String interfaceName) {
        map.remove(interfaceName);
    }
}
