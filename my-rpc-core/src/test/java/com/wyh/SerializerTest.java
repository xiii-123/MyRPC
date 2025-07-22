package com.wyh;
import com.wyh.myrpc.Serializer.Serializer;
import com.wyh.myrpc.Serializer.SerializerFactory;
import com.wyh.myrpc.Serializer.SerializerKeys;

public class SerializerTest {
    public static void main(String[] args){
        Serializer serializer = SerializerFactory.getInstance(SerializerKeys.JDK);
        System.out.println(serializer);
    }
}
