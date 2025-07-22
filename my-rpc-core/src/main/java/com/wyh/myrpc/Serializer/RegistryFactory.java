package com.wyh.myrpc.Serializer;

import com.wyh.myrpc.registry.EtcdRegistry;
import com.wyh.myrpc.registry.Registry;
import com.wyh.myrpc.spi.SpiLoader;

public class RegistryFactory {
    static {
        SpiLoader.load(Registry.class);
    }

    private static final Registry DEFAULT_REGISTRY = new EtcdRegistry();

    public static Registry getInstance(String key) {
        return SpiLoader.getInstance(Registry.class, key);
    }
}
