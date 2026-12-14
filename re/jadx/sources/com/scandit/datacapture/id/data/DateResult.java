package com.scandit.datacapture.id.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateResult.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DateResult {
    public final Integer day;
    public final Integer month;
    public final int year;

    public DateResult(int i2, Integer num, Integer num2) {
        this.day = num;
        this.month = num2;
        this.year = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(DateResult.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.scandit.datacapture.id.data.DateResult");
        DateResult dateResult = (DateResult) obj;
        return Intrinsics.areEqual(this.day, dateResult.day) && Intrinsics.areEqual(this.month, dateResult.month) && this.year == dateResult.year;
    }

    public final int hashCode() {
        Integer num = this.day;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.month;
        return ((iIntValue + (num2 != null ? num2.intValue() : 0)) * 31) + this.year;
    }
}
