package com.amazon.accesspointdxcore.model.common.enums;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public enum StopType {
    DELIVERY("del"),
    PICKUP("pkp"),
    COMMINGLE("cmg");

    private String value;

    StopType(String str) {
        this.value = str;
    }

    public static StopType fromValue(String str) {
        if (str == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        for (StopType stopType : values()) {
            if (stopType.value.equals(str)) {
                return stopType;
            }
        }
        throw new IllegalArgumentException("Invalid StopType value ".concat(str));
    }

    public String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "StopType." + name() + "(value=" + getValue() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
