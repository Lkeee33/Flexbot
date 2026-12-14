package com.kizitonwose.calendar.core;

import androidx.compose.runtime.Immutable;
import java.io.Serializable;
import java.time.YearMonth;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarMonth.kt */
/* JADX INFO: loaded from: classes16.dex */
@Immutable
public final class CalendarMonth implements Serializable {
    public final List<List<CalendarDay>> weekDays;
    public final YearMonth yearMonth;

    /* JADX WARN: Multi-variable type inference failed */
    public CalendarMonth(YearMonth yearMonth, List<? extends List<CalendarDay>> weekDays) {
        Intrinsics.checkNotNullParameter(yearMonth, "yearMonth");
        Intrinsics.checkNotNullParameter(weekDays, "weekDays");
        this.yearMonth = yearMonth;
        this.weekDays = weekDays;
    }

    public static CalendarMonth copy$default(CalendarMonth calendarMonth, YearMonth yearMonth, List weekDays, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            yearMonth = calendarMonth.yearMonth;
        }
        if ((i2 & 2) != 0) {
            weekDays = calendarMonth.weekDays;
        }
        calendarMonth.getClass();
        Intrinsics.checkNotNullParameter(yearMonth, "yearMonth");
        Intrinsics.checkNotNullParameter(weekDays, "weekDays");
        return new CalendarMonth(yearMonth, weekDays);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(CalendarMonth.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.kizitonwose.calendar.core.CalendarMonth");
        CalendarMonth calendarMonth = (CalendarMonth) obj;
        if (!Intrinsics.areEqual(this.yearMonth, calendarMonth.yearMonth)) {
            return false;
        }
        List<List<CalendarDay>> list = this.weekDays;
        return Intrinsics.areEqual(CollectionsKt___CollectionsKt.first((List) CollectionsKt___CollectionsKt.first((List) list)), CollectionsKt___CollectionsKt.first((List) CollectionsKt___CollectionsKt.first((List) calendarMonth.weekDays))) && Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) CollectionsKt___CollectionsKt.last((List) list)), CollectionsKt___CollectionsKt.last((List) CollectionsKt___CollectionsKt.last((List) calendarMonth.weekDays)));
    }

    public final int hashCode() {
        int iHashCode = this.yearMonth.hashCode() * 31;
        List<List<CalendarDay>> list = this.weekDays;
        return ((CalendarDay) CollectionsKt___CollectionsKt.last((List) CollectionsKt___CollectionsKt.last((List) list))).hashCode() + ((((CalendarDay) CollectionsKt___CollectionsKt.first((List) CollectionsKt___CollectionsKt.first((List) list))).hashCode() + iHashCode) * 31);
    }

    public final String toString() {
        List<List<CalendarDay>> list = this.weekDays;
        return "CalendarMonth { first = " + CollectionsKt___CollectionsKt.first((List<? extends Object>) CollectionsKt___CollectionsKt.first((List) list)) + ", last = " + CollectionsKt___CollectionsKt.last((List<? extends Object>) CollectionsKt___CollectionsKt.last((List) list)) + " } ";
    }
}
