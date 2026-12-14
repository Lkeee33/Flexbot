package com.kizitonwose.calendar.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.time.LocalDate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeekData.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class WeekDateRange {
    public final LocalDate endDateAdjusted;
    public final LocalDate startDateAdjusted;

    public WeekDateRange(LocalDate startDateAdjusted, LocalDate endDateAdjusted) {
        Intrinsics.checkNotNullParameter(startDateAdjusted, "startDateAdjusted");
        Intrinsics.checkNotNullParameter(endDateAdjusted, "endDateAdjusted");
        this.startDateAdjusted = startDateAdjusted;
        this.endDateAdjusted = endDateAdjusted;
    }

    public static WeekDateRange copy$default(WeekDateRange weekDateRange, LocalDate startDateAdjusted, LocalDate endDateAdjusted, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            startDateAdjusted = weekDateRange.startDateAdjusted;
        }
        if ((i2 & 2) != 0) {
            endDateAdjusted = weekDateRange.endDateAdjusted;
        }
        weekDateRange.getClass();
        Intrinsics.checkNotNullParameter(startDateAdjusted, "startDateAdjusted");
        Intrinsics.checkNotNullParameter(endDateAdjusted, "endDateAdjusted");
        return new WeekDateRange(startDateAdjusted, endDateAdjusted);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WeekDateRange)) {
            return false;
        }
        WeekDateRange weekDateRange = (WeekDateRange) obj;
        return Intrinsics.areEqual(this.startDateAdjusted, weekDateRange.startDateAdjusted) && Intrinsics.areEqual(this.endDateAdjusted, weekDateRange.endDateAdjusted);
    }

    public final int hashCode() {
        return this.endDateAdjusted.hashCode() + (this.startDateAdjusted.hashCode() * 31);
    }

    public final String toString() {
        return "WeekDateRange(startDateAdjusted=" + this.startDateAdjusted + ", endDateAdjusted=" + this.endDateAdjusted + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
