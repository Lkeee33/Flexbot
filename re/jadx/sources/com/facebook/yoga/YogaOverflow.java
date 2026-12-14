package com.facebook.yoga;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes5.dex */
public enum YogaOverflow {
    VISIBLE(0),
    HIDDEN(1),
    SCROLL(2);

    private final int mIntValue;

    YogaOverflow(int i2) {
        this.mIntValue = i2;
    }

    public static YogaOverflow fromInt(int i2) {
        if (i2 == 0) {
            return VISIBLE;
        }
        if (i2 == 1) {
            return HIDDEN;
        }
        if (i2 == 2) {
            return SCROLL;
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Unknown enum value: "));
    }

    public int intValue() {
        return this.mIntValue;
    }
}
