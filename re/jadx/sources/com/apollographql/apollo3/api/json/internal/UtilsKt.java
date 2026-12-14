package com.apollographql.apollo3.api.json.internal;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class UtilsKt {
    /* JADX INFO: renamed from: -DoubleToIntExact, reason: not valid java name */
    public static final int m20245DoubleToIntExact(double d2) {
        int i2 = (int) d2;
        if (i2 == d2) {
            return i2;
        }
        throw new IllegalStateException((d2 + " cannot be converted to Int").toString());
    }

    /* JADX INFO: renamed from: -DoubleToLongExact, reason: not valid java name */
    public static final long m20246DoubleToLongExact(double d2) {
        long j2 = (long) d2;
        if (j2 == d2) {
            return j2;
        }
        throw new IllegalStateException((d2 + " cannot be converted to Long").toString());
    }

    /* JADX INFO: renamed from: -LongToDoubleExact, reason: not valid java name */
    public static final double m20247LongToDoubleExact(long j2) {
        double d2 = j2;
        if (((long) d2) == j2) {
            return d2;
        }
        throw new IllegalStateException((j2 + " cannot be converted to Double").toString());
    }

    /* JADX INFO: renamed from: -LongToIntExact, reason: not valid java name */
    public static final int m20248LongToIntExact(long j2) {
        int i2 = (int) j2;
        if (i2 == j2) {
            return i2;
        }
        throw new IllegalStateException((j2 + " cannot be converted to Int").toString());
    }
}
