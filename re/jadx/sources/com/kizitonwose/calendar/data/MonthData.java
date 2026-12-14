package com.kizitonwose.calendar.data;

import a.F$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.kizitonwose.calendar.core.CalendarDay;
import com.kizitonwose.calendar.core.CalendarMonth;
import com.kizitonwose.calendar.core.DayPosition;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: MonthData.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class MonthData {
    public final CalendarMonth calendarMonth;
    public final LocalDate firstDay;
    public final int inDays;
    public final YearMonth month;
    public final YearMonth nextMonth;
    public final int outDays;
    public final YearMonth previousMonth;
    public final List<List<Integer>> rows;

    public MonthData(YearMonth month, int i2, int i3) {
        DayPosition dayPosition;
        Intrinsics.checkNotNullParameter(month, "month");
        this.month = month;
        this.inDays = i2;
        this.outDays = i3;
        int iLengthOfMonth = month.lengthOfMonth() + i2 + i3;
        this.firstDay = com.kizitonwose.calendar.core.ExtensionsKt.atStartOfMonth(month).minusDays(i2);
        List<List<Integer>> listChunked = CollectionsKt___CollectionsKt.chunked(RangesKt___RangesKt.until(0, iLengthOfMonth), 7);
        this.rows = listChunked;
        this.previousMonth = com.kizitonwose.calendar.core.ExtensionsKt.getPreviousMonth(month);
        this.nextMonth = com.kizitonwose.calendar.core.ExtensionsKt.getNextMonth(month);
        List<List<Integer>> list = listChunked;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) it.next();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                LocalDate date = this.firstDay.plusDays(((Number) it2.next()).intValue());
                Intrinsics.checkNotNullExpressionValue(date, "date");
                YearMonth yearMonth = com.kizitonwose.calendar.core.ExtensionsKt.getYearMonth(date);
                YearMonth yearMonth2 = this.month;
                if (Intrinsics.areEqual(yearMonth, yearMonth2)) {
                    dayPosition = DayPosition.MonthDate;
                } else if (Intrinsics.areEqual(yearMonth, this.previousMonth)) {
                    dayPosition = DayPosition.InDate;
                } else {
                    if (!Intrinsics.areEqual(yearMonth, this.nextMonth)) {
                        throw new IllegalArgumentException("Invalid date: " + date + " in month: " + yearMonth2);
                    }
                    dayPosition = DayPosition.OutDate;
                }
                arrayList2.add(new CalendarDay(date, dayPosition));
            }
            arrayList.add(arrayList2);
        }
        this.calendarMonth = new CalendarMonth(month, arrayList);
    }

    public static MonthData copy$default(MonthData monthData, YearMonth month, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            month = monthData.month;
        }
        if ((i4 & 2) != 0) {
            i2 = monthData.inDays;
        }
        if ((i4 & 4) != 0) {
            i3 = monthData.outDays;
        }
        monthData.getClass();
        Intrinsics.checkNotNullParameter(month, "month");
        return new MonthData(month, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MonthData)) {
            return false;
        }
        MonthData monthData = (MonthData) obj;
        return Intrinsics.areEqual(this.month, monthData.month) && this.inDays == monthData.inDays && this.outDays == monthData.outDays;
    }

    public final int hashCode() {
        return Integer.hashCode(this.outDays) + F$$ExternalSyntheticOutline0.m(this.inDays, this.month.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MonthData(month=");
        sb.append(this.month);
        sb.append(", inDays=");
        sb.append(this.inDays);
        sb.append(", outDays=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.outDays, sb);
    }
}
