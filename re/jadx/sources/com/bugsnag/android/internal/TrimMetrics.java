package com.bugsnag.android.internal;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: InternalMetrics.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class TrimMetrics {
    public final int dataTrimmed;
    public final int itemsTrimmed;

    public TrimMetrics(int i2, int i3) {
        this.itemsTrimmed = i2;
        this.dataTrimmed = i3;
    }

    public static TrimMetrics copy$default(TrimMetrics trimMetrics, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = trimMetrics.itemsTrimmed;
        }
        if ((i4 & 2) != 0) {
            i3 = trimMetrics.dataTrimmed;
        }
        trimMetrics.getClass();
        return new TrimMetrics(i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrimMetrics)) {
            return false;
        }
        TrimMetrics trimMetrics = (TrimMetrics) obj;
        return this.itemsTrimmed == trimMetrics.itemsTrimmed && this.dataTrimmed == trimMetrics.dataTrimmed;
    }

    public final int hashCode() {
        return Integer.hashCode(this.dataTrimmed) + (Integer.hashCode(this.itemsTrimmed) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrimMetrics(itemsTrimmed=");
        sb.append(this.itemsTrimmed);
        sb.append(", dataTrimmed=");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.dataTrimmed, ')');
    }
}
