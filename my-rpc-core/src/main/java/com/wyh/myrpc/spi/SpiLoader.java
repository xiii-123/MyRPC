package com.wyh.myrpc.spi;

import cn.hutool.core.io.resource.ResourceUtil;
import com.wyh.myrpc.Serializer.Serializer;
import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
public class SpiLoader {
    private static Map<String, Map<String,  Class<?>>> loaderMap = new ConcurrentHashMap<>();

    private static Map<String, Object> instanceCache = new ConcurrentHashMap<>();

    private static final String RPC_SYSTEM_SPI_DIR = "META-INF/rpc/system";

    private static final String RPC_CUSTOM_SPI_DIR = "META-INF/rpc/custom";

    private static final String[] SCAN_DIRS = new String[]{RPC_SYSTEM_SPI_DIR, RPC_CUSTOM_SPI_DIR};

    private static final List<Class<?>> LOAD_CLASS_LIST = Arrays.asList(Serializer.class);

    public static void loadAll(){
        log.info("load all spi");
        for(Class<?> clazz : LOAD_CLASS_LIST){
            load(clazz);
        }
    }

    public static <T> T getInstance(Class<T> clazz, String key){
        Map<String, Class<?>> keyClassMap = loaderMap.get(clazz.getName());
        if (keyClassMap == null) {
            throw new RuntimeException("no spi found for: " + clazz);
        }
        if (!keyClassMap.containsKey(key)){
            throw new RuntimeException("no spi found for: " + clazz + " with key: " + key);
        }

        Class<?> implClass = keyClassMap.get(key);
        String implClassName = implClass.getName();

        if (!instanceCache.containsKey(implClassName)){
            try {
                instanceCache.put(implClassName, implClass.newInstance());
            } catch (InstantiationException | IllegalAccessException e) {
                throw new RuntimeException("create instance error: " + key, e);
            }
        }
        return (T) instanceCache.get(implClassName);
    }

    public static Map<String, Class<?>> load(Class<?> loadClass){
        log.info("load spi: {}", loadClass);
        Map<String, Class<?>> keyClassMap = new HashMap<>();

        for (String dir : SCAN_DIRS) {
            List<URL> resources = ResourceUtil.getResources(dir + File.separator + loadClass.getName());
            for (URL resource : resources) {
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(resource.openStream());
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    String line;
                    while ((line = bufferedReader.readLine()) != null) {
                        String[] strings = line.split("=");
                        if (strings.length == 2) {
                            String key = strings[0];
                            String className = strings[1];
                            try {
                                Class<?> clazz = Class.forName(className);
                                keyClassMap.put(key, clazz);
                            } catch (ClassNotFoundException e) {
                                log.error("class not found: {}", className);
                            }
                        }
                    }
                } catch (IOException e) {
                    log.error("load spi error: {}", e.getMessage());
                }
            }
        }
        loaderMap.put(loadClass.getName(), keyClassMap);
        return keyClassMap;
    }
}
