package com.wyh.myrpcspringbootstarter.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import com.wyh.myrpc.constant.RpcConstant;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface RpcReference {
    Class<?> interfaceClass() default void.class;

    String ServiceVersion() default RpcConstant.DEFAULT_SERVICE_VERSION;
}
