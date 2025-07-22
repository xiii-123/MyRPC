package com.wyh.myrpc.server.tpc;

import com.wyh.myrpc.model.RpcRequest;
import com.wyh.myrpc.model.RpcResponse;
import com.wyh.myrpc.protocol.ProtocolMessage;
import com.wyh.myrpc.protocol.ProtocolMessageDecoder;
import com.wyh.myrpc.protocol.ProtocolMessageEncoder;
import com.wyh.myrpc.protocol.ProtocolMessageTypeEnum;
import com.wyh.myrpc.protocol.ProtocolMessageStatusEnum;
import com.wyh.myrpc.registry.LocalRegistry;
import io.vertx.core.Handler;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.net.NetSocket;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.lang.reflect.Method;

@Slf4j
public class TcpServerHandler implements Handler<NetSocket> {
    @Override
    public void handle(NetSocket netSocket) {
        TcpBufferHandlerWrapper bufferHandlerWrapper = new TcpBufferHandlerWrapper(buffer -> {
            // 解码
            ProtocolMessage<RpcRequest> protocolMessage;
            try {
                protocolMessage = (ProtocolMessage<RpcRequest>) ProtocolMessageDecoder.decode(buffer);
            } catch (Exception e) {
                throw new RuntimeException("message decode error",e);
            }

            RpcRequest request = protocolMessage.getBody();
            ProtocolMessage.Header header = protocolMessage.getHeader();

            // 处理请求并创建响应
            RpcResponse response = new RpcResponse();
            try {
                Class<?> implClass = LocalRegistry.get(request.getServiceName());
                Method method = implClass.getMethod(request.getMethodName(), request.getParameterTypes());
                Object result = method.invoke(implClass.newInstance(), request.getArgs());
                response.setData(result);
                response.setDataType(result.getClass());
                response.setMessage("ok");
            } catch (Exception e) {
                e.printStackTrace();
                response.setMessage(e.getMessage());
                response.setException(e);
            }

            // 编码并发送响应
            header.setType((byte)ProtocolMessageTypeEnum.RESPONSE.getKey());
            header.setStatus((byte)ProtocolMessageStatusEnum.OK.getValue());
            ProtocolMessage<RpcResponse> message = new ProtocolMessage<>(header, response);
            try {
                Buffer encode = ProtocolMessageEncoder.encode(message);
                log.info("response:{}",encode);
                netSocket.write(encode);
            } catch (IOException e) {
                throw new RuntimeException("message encode error",e);
            }
        });
        netSocket.handler(bufferHandlerWrapper);
    }
}
