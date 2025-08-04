package com.wyh.myrpc.model;

import lombok.Data;

@Data
public class ServiceRegisterInfo<T> {
    private String serviceName;

    private Class<? extends T> implClass;
}
