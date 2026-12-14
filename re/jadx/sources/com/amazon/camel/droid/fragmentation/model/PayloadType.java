package com.amazon.camel.droid.fragmentation.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public enum PayloadType {
    FIRST(1),
    CONTINUATION(2);

    private static Map map = new HashMap();
    private Integer value;

    static {
        for (PayloadType payloadType : values()) {
            map.put(payloadType.value, payloadType);
        }
    }

    PayloadType(Integer num) {
        this.value = num;
    }

    public static PayloadType valueOf(int i2) {
        return (PayloadType) map.get(Integer.valueOf(i2));
    }

    public Integer getValue() {
        return this.value;
    }
}
