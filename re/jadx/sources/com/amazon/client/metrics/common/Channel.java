package com.amazon.client.metrics.common;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes23.dex */
public enum Channel {
    LOCATION,
    ANONYMOUS,
    NON_ANONYMOUS;

    public static Channel fromInt(int i2) {
        if (i2 < 0 || i2 >= values().length) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid Channel "));
        }
        return values()[i2];
    }
}
