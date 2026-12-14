package com.google.common.collect;

/* JADX INFO: loaded from: classes12.dex */
public enum BoundType {
    OPEN(false),
    CLOSED(true);

    final boolean inclusive;

    BoundType(boolean z2) {
        this.inclusive = z2;
    }

    public static BoundType forBoolean(boolean z2) {
        return z2 ? CLOSED : OPEN;
    }
}
