package com.bugsnag.android.performance.internal.util;

import androidx.annotation.RestrictTo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FixedRingBuffer.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class FixedRingBuffer<T> {
    public int tail;
    public final T[] values;

    public FixedRingBuffer(T[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.values = values;
    }

    public static /* synthetic */ void getValues$annotations() {
    }

    public final int countItemsBetween(int i2, int i3) {
        int i4 = this.tail;
        T[] tArr = this.values;
        int length = i4 - tArr.length;
        if (i3 < length) {
            return 0;
        }
        return Math.min(i3 - Math.max(i2, length), Math.min(tArr.length, this.tail));
    }
}
