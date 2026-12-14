package com.facebook.yoga;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes5.dex */
public enum YogaWrap {
    NO_WRAP(0),
    WRAP(1),
    WRAP_REVERSE(2);

    private final int mIntValue;

    YogaWrap(int i2) {
        this.mIntValue = i2;
    }

    public static YogaWrap fromInt(int i2) {
        if (i2 == 0) {
            return NO_WRAP;
        }
        if (i2 == 1) {
            return WRAP;
        }
        if (i2 == 2) {
            return WRAP_REVERSE;
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Unknown enum value: "));
    }

    public int intValue() {
        return this.mIntValue;
    }
}
