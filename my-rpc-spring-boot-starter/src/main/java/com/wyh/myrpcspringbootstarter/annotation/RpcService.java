package com.wyh.myrpcspringbootstarter.annotation;

import com.wyh.myrpc.constant.RpcConstant;
import com.wyh.myrpc.fault.retry.RetryStrategyKeys;
import com.wyh.myrpc.fault.tolerant.TolerantStrategyKeys;
import com.wyh.myrpc.loadbalancer.LoadBalancerKeys;
import org.springframework.stereotype.Component;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Component
public @interface RpcService {
    Class<?> interfaceClass() default void.class;
    String ServiceVersion() default RpcConstant.DEFAULT_SERVICE_VERSION;
    String LoadBalancer() default LoadBalancerKeys.RANDOM;
    String retryStrategy() default RetryStrategyKeys.NO;
    String TolerantStrategy() default TolerantStrategyKeys.FAIL_FAST;
    boolean Mock() default false;
}
