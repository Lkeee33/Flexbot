package com.kizitonwose.calendar.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.kizitonwose.calendar.core.Week;
import com.kizitonwose.calendar.core.WeekDay;
import com.kizitonwose.calendar.core.WeekDayPosition;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: WeekData.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class WeekData {
    public final LocalDate desiredEndDate;
    public final LocalDate desiredStartDate;
    public final LocalDate firstDayInWeek;
    public final Week week;

    public WeekData(LocalDate firstDayInWeek, LocalDate desiredStartDate, LocalDate desiredEndDate) {
        Intrinsics.checkNotNullParameter(firstDayInWeek, "firstDayInWeek");
        Intrinsics.checkNotNullParameter(desiredStartDate, "desiredStartDate");
        Intrinsics.checkNotNullParameter(desiredEndDate, "desiredEndDate");
        this.firstDayInWeek = firstDayInWeek;
        this.desiredStartDate = desiredStartDate;
        this.desiredEndDate = desiredEndDate;
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, 7);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            LocalDate date = this.firstDayInWeek.plusDays(((IntIterator) it).nextInt());
            WeekDayPosition weekDayPosition = date.compareTo((ChronoLocalDate) this.desiredStartDate) < 0 ? WeekDayPosition.InDate : date.compareTo((ChronoLocalDate) this.desiredEndDate) > 0 ? WeekDayPosition.OutDate : WeekDayPosition.RangeDate;
            Intrinsics.checkNotNullExpressionValue(date, "date");
            arrayList.add(new WeekDay(date, weekDayPosition));
        }
        this.week = new Week(arrayList);
    }

    public static WeekData copy$default(WeekData weekData, LocalDate firstDayInWeek, LocalDate desiredStartDate, LocalDate desiredEndDate, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            firstDayInWeek = weekData.firstDayInWeek;
        }
        if ((i2 & 2) != 0) {
            desiredStartDate = weekData.desiredStartDate;
        }
        if ((i2 & 4) != 0) {
            desiredEndDate = weekData.desiredEndDate;
        }
        weekData.getClass();
        Intrinsics.checkNotNullParameter(firstDayInWeek, "firstDayInWeek");
        Intrinsics.checkNotNullParameter(desiredStartDate, "desiredStartDate");
        Intrinsics.checkNotNullParameter(desiredEndDate, "desiredEndDate");
        return new WeekData(firstDayInWeek, desiredStartDate, desiredEndDate);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WeekData)) {
            return false;
        }
        WeekData weekData = (WeekData) obj;
        return Intrinsics.areEqual(this.firstDayInWeek, weekData.firstDayInWeek) && Intrinsics.areEqual(this.desiredStartDate, weekData.desiredStartDate) && Intrinsics.areEqual(this.desiredEndDate, weekData.desiredEndDate);
    }

    public final int hashCode() {
        return this.desiredEndDate.hashCode() + ((this.desiredStartDate.hashCode() + (this.firstDayInWeek.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "WeekData(firstDayInWeek=" + this.firstDayInWeek + ", desiredStartDate=" + this.desiredStartDate + ", desiredEndDate=" + this.desiredEndDate + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
