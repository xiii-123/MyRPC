package com.wyh.myrpc.Serializer;

import com.wyh.myrpc.spi.SpiLoader;

public class SerializerFactory {

    static{
        SpiLoader.load(Serializer.class);
    }
    private static final Serializer DEFAULT_SERIALIZER = new JdkSerializer();

    public static Serializer getInstance(String key) {
        return SpiLoader.getInstance(Serializer.class, key);
    }
}
