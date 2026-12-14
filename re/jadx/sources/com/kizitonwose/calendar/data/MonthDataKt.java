package com.kizitonwose.calendar.data;

import com.kizitonwose.calendar.core.OutDateStyle;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonthData.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class MonthDataKt {
    public static final MonthData getCalendarMonthData(YearMonth startMonth, int i2, DayOfWeek firstDayOfWeek, OutDateStyle outDateStyle) {
        Intrinsics.checkNotNullParameter(startMonth, "startMonth");
        Intrinsics.checkNotNullParameter(firstDayOfWeek, "firstDayOfWeek");
        Intrinsics.checkNotNullParameter(outDateStyle, "outDateStyle");
        YearMonth month = startMonth.plusMonths(i2);
        Intrinsics.checkNotNullExpressionValue(month, "month");
        DayOfWeek dayOfWeek = com.kizitonwose.calendar.core.ExtensionsKt.atStartOfMonth(month).getDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dayOfWeek, "firstDay.dayOfWeek");
        int iDaysUntil = ExtensionsKt.daysUntil(firstDayOfWeek, dayOfWeek);
        int iLengthOfMonth = month.lengthOfMonth() + iDaysUntil;
        int i3 = iLengthOfMonth % 7;
        int i4 = i3 != 0 ? 7 - i3 : 0;
        return new MonthData(month, iDaysUntil, i4 + (outDateStyle != OutDateStyle.EndOfRow ? (6 - ((iLengthOfMonth + i4) / 7)) * 7 : 0));
    }

    public static final MonthData getHeatMapCalendarMonthData(YearMonth startMonth, int i2, DayOfWeek firstDayOfWeek) {
        int iDaysUntil;
        Intrinsics.checkNotNullParameter(startMonth, "startMonth");
        Intrinsics.checkNotNullParameter(firstDayOfWeek, "firstDayOfWeek");
        YearMonth month = startMonth.plusMonths(i2);
        Intrinsics.checkNotNullExpressionValue(month, "month");
        LocalDate localDateAtStartOfMonth = com.kizitonwose.calendar.core.ExtensionsKt.atStartOfMonth(month);
        if (i2 == 0) {
            DayOfWeek dayOfWeek = localDateAtStartOfMonth.getDayOfWeek();
            Intrinsics.checkNotNullExpressionValue(dayOfWeek, "firstDay.dayOfWeek");
            iDaysUntil = ExtensionsKt.daysUntil(firstDayOfWeek, dayOfWeek);
        } else {
            DayOfWeek dayOfWeek2 = localDateAtStartOfMonth.getDayOfWeek();
            Intrinsics.checkNotNullExpressionValue(dayOfWeek2, "firstDay.dayOfWeek");
            iDaysUntil = -ExtensionsKt.daysUntil(dayOfWeek2, firstDayOfWeek);
        }
        int iLengthOfMonth = (month.lengthOfMonth() + iDaysUntil) % 7;
        return new MonthData(month, iDaysUntil, iLengthOfMonth != 0 ? 7 - iLengthOfMonth : 0);
    }

    public static final int getMonthIndex(YearMonth startMonth, YearMonth targetMonth) {
        Intrinsics.checkNotNullParameter(startMonth, "startMonth");
        Intrinsics.checkNotNullParameter(targetMonth, "targetMonth");
        return (int) ChronoUnit.MONTHS.between(startMonth, targetMonth);
    }

    public static final int getMonthIndicesCount(YearMonth startMonth, YearMonth endMonth) {
        Intrinsics.checkNotNullParameter(startMonth, "startMonth");
        Intrinsics.checkNotNullParameter(endMonth, "endMonth");
        return getMonthIndex(startMonth, endMonth) + 1;
    }
}
