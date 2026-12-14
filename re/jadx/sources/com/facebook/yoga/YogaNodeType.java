package com.facebook.yoga;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes5.dex */
public enum YogaNodeType {
    DEFAULT(0),
    TEXT(1);

    private final int mIntValue;

    YogaNodeType(int i2) {
        this.mIntValue = i2;
    }

    public static YogaNodeType fromInt(int i2) {
        if (i2 == 0) {
            return DEFAULT;
        }
        if (i2 == 1) {
            return TEXT;
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Unknown enum value: "));
    }

    public int intValue() {
        return this.mIntValue;
    }
}
