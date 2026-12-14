package com.kizitonwose.calendar.core;

import androidx.compose.runtime.Immutable;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Week.kt */
/* JADX INFO: loaded from: classes16.dex */
@Immutable
public final class Week implements Serializable {
    public final List<WeekDay> days;

    public Week(List<WeekDay> days) {
        Intrinsics.checkNotNullParameter(days, "days");
        this.days = days;
    }

    public static Week copy$default(Week week, List days, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            days = week.days;
        }
        week.getClass();
        Intrinsics.checkNotNullParameter(days, "days");
        return new Week(days);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(Week.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.kizitonwose.calendar.core.Week");
        Week week = (Week) obj;
        List<WeekDay> list = this.days;
        return Intrinsics.areEqual(CollectionsKt___CollectionsKt.first((List) list), CollectionsKt___CollectionsKt.first((List) week.days)) && Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) list), CollectionsKt___CollectionsKt.last((List) week.days));
    }

    public final int hashCode() {
        List<WeekDay> list = this.days;
        return ((WeekDay) CollectionsKt___CollectionsKt.last((List) list)).hashCode() + (((WeekDay) CollectionsKt___CollectionsKt.first((List) list)).hashCode() * 31);
    }

    public final String toString() {
        List<WeekDay> list = this.days;
        return "Week { first = " + CollectionsKt___CollectionsKt.first((List<? extends Object>) list) + ", last = " + CollectionsKt___CollectionsKt.last((List<? extends Object>) list) + " } ";
    }
}
