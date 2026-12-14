package com.amazon.camel.droid.common.utils;

/* JADX INFO: loaded from: classes23.dex */
public final class BitUtils {
    private BitUtils() {
    }

    public static boolean isKthBitSet(int i2, int i3) {
        return (i2 & (1 << (i3 - 1))) > 0;
    }

    public static int setKthBit(int i2, int i3) {
        return i2 | (1 << i3);
    }
}
