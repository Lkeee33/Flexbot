package com.amazon.accesspoint.security.message;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/* JADX INFO: loaded from: classes22.dex */
public enum DeviceResponseCode {
    SUCCESS(0),
    UNSUPPORTED_ALGORITHM_SUITE(1),
    KEYS_VERIFICATION_FAILED(2),
    SESSION_KEYS_EXPIRED(3),
    INTERNAL_ERROR(4);

    private int code;

    DeviceResponseCode(int i2) {
        this.code = i2;
    }

    public static DeviceResponseCode forCode(int i2) {
        for (DeviceResponseCode deviceResponseCode : values()) {
            if (deviceResponseCode.code == i2) {
                return deviceResponseCode;
            }
        }
        return null;
    }

    @JsonCreator
    public static DeviceResponseCode forValue(String str) {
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
