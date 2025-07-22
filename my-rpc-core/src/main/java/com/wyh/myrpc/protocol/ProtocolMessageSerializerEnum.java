package com.wyh.myrpc.protocol;

import cn.hutool.json.JSON;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public enum ProtocolMessageSerializerEnum {
    JDK(0, "jdk"),
    JSON(1, "json"),
    KRYO(2, "kryo"),
    HESSIAN(3, "hessian");


    private final int key;

    private final String value;

    private ProtocolMessageSerializerEnum(int key, String value) {
        this.key = key;
        this.value = value;
    }

    public static List<String> getValues(){
        return Arrays.stream(values()).map(item -> item.value).collect(Collectors.toList());
    }

    public static ProtocolMessageSerializerEnum getEnumByKey(int key) {
        for (ProtocolMessageSerializerEnum aneEnum : ProtocolMessageSerializerEnum.values()) {
            if (aneEnum.key == key) {
                return aneEnum;
            }
        }
        return null;
    }

    public static ProtocolMessageSerializerEnum getEnumByValue(String value) {
        for (ProtocolMessageSerializerEnum aneEnum : ProtocolMessageSerializerEnum.values()) {
            if (aneEnum.value.equals(value)) {
                return aneEnum;
            }
        }
        return null;
    }
}
