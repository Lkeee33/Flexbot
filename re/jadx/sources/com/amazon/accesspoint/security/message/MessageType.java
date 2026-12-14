package com.amazon.accesspoint.security.message;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/* JADX INFO: loaded from: classes22.dex */
public enum MessageType {
    SECURITY(1),
    USER_MESSAGE(2);

    private int code;

    MessageType(int i2) {
        this.code = i2;
    }

    public static MessageType forCode(int i2) {
        for (MessageType messageType : values()) {
            if (messageType.code == i2) {
                return messageType;
            }
        }
        return null;
    }

    @JsonCreator
    public static MessageType forValue(String str) {
        return forCode(Integer.parseInt(str));
    }

    public int getCode() {
        return this.code;
    }

    @JsonValue
    public int toValue() {
        return getCode();
    }
}
