package com.wyh;

import com.wyh.myrpc.fault.retry.FixedIntervalRetryStrategy;
import com.wyh.myrpc.fault.retry.NoRetryStrategy;
import com.wyh.myrpc.fault.retry.RetryStrategy;
import com.wyh.myrpc.model.RpcResponse;
import org.junit.Test;

public class RetryStrategyTest {
    RetryStrategy retryStrategy = new FixedIntervalRetryStrategy();

    @Test
    public void doRetry(){
        try {
            RpcResponse response = retryStrategy.doRetry(() -> {
                System.out.println("测试重试");
                throw new RuntimeException();
            });
            System.out.println(response);
        } catch (Exception e){
            System.out.println("重试多次失败");
            e.printStackTrace();
        }
    }
}
