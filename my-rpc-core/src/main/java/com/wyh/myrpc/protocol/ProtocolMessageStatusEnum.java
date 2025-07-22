package com.wyh.myrpc.protocol;

import lombok.Getter;

@Getter
public enum ProtocolMessageStatusEnum {
    OK("ok",200),
    BAD_REQUEST("bad request",400),
    BAD_RESPONSE("bad response",500);

    private final String message;

    private final int value;

    ProtocolMessageStatusEnum(String message, int value) {
        this.message = message;
        this.value = value;
    }

    public static ProtocolMessageStatusEnum getEnumByValue(int value){
        for (ProtocolMessageStatusEnum statusEnum : ProtocolMessageStatusEnum.values()) {
            if (statusEnum.value == value) {
                return statusEnum;
            }
        }
        return null;
    }
}
