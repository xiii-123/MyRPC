package com.wyh.myrpc.protocol;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProtocolMessage<T> {
    private Header header;

    private T body;
    @Data
    public static class Header {
        private byte magic;
        private byte version;
        private byte type;
        private byte serializer;
        private byte status;
        private long requestId;
        private int bodyLength;
    }

}
