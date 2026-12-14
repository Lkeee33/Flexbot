package com.amazon.client.metrics.common;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes23.dex */
public enum DataPointType {
    CT,
    TI,
    DV,
    CK;

    public static DataPointType fromInt(int i2) {
        if (i2 < 0 || i2 > values().length) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid DataPointType: "));
        }
        return values()[i2];
    }
}
