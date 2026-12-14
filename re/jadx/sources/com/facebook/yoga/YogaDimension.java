package com.facebook.yoga;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes5.dex */
public enum YogaDimension {
    WIDTH(0),
    HEIGHT(1);

    private final int mIntValue;

    YogaDimension(int i2) {
        this.mIntValue = i2;
    }

    public static YogaDimension fromInt(int i2) {
        if (i2 == 0) {
            return WIDTH;
        }
        if (i2 == 1) {
            return HEIGHT;
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Unknown enum value: "));
    }

    public int intValue() {
        return this.mIntValue;
    }
}
