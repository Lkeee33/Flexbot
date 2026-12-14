package com.facebook.yoga;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes5.dex */
public enum YogaDirection {
    INHERIT(0),
    LTR(1),
    RTL(2);

    private final int mIntValue;

    YogaDirection(int i2) {
        this.mIntValue = i2;
    }

    public static YogaDirection fromInt(int i2) {
        if (i2 == 0) {
            return INHERIT;
        }
        if (i2 == 1) {
            return LTR;
        }
        if (i2 == 2) {
            return RTL;
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Unknown enum value: "));
    }

    public int intValue() {
        return this.mIntValue;
    }
}
