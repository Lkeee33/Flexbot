package com.amazon.client.metrics.thirdparty;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes23.dex */
public enum Priority {
    NORMAL,
    HIGH,
    RESERVED_FOR_LOCATION_SERVICE,
    RESERVED_FOR_NON_ANONYMOUS_METRICS,
    CRITICAL;

    public static Priority fromInt(int i2) {
        if (i2 < 0 || i2 > values().length) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "invalid priority "));
        }
        return values()[i2];
    }
}
