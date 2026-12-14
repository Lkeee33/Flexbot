package com.kizitonwose.calendar.data;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeekData.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class WeekDataKt {
    public static final WeekDateRange getWeekCalendarAdjustedRange(LocalDate startDate, LocalDate endDate, DayOfWeek firstDayOfWeek) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(firstDayOfWeek, "firstDayOfWeek");
        DayOfWeek dayOfWeek = startDate.getDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dayOfWeek, "startDate.dayOfWeek");
        LocalDate startDateAdjusted = startDate.minusDays(ExtensionsKt.daysUntil(firstDayOfWeek, dayOfWeek));
        LocalDate endDateAdjusted = startDateAdjusted.plusWeeks((int) ChronoUnit.WEEKS.between(startDateAdjusted, endDate)).plusDays(6L);
        Intrinsics.checkNotNullExpressionValue(startDateAdjusted, "startDateAdjusted");
        Intrinsics.checkNotNullExpressionValue(endDateAdjusted, "endDateAdjusted");
        return new WeekDateRange(startDateAdjusted, endDateAdjusted);
    }

    public static final WeekData getWeekCalendarData(LocalDate startDateAdjusted, int i2, LocalDate desiredStartDate, LocalDate desiredEndDate) {
        Intrinsics.checkNotNullParameter(startDateAdjusted, "startDateAdjusted");
        Intrinsics.checkNotNullParameter(desiredStartDate, "desiredStartDate");
        Intrinsics.checkNotNullParameter(desiredEndDate, "desiredEndDate");
        LocalDate firstDayInWeek = startDateAdjusted.plusWeeks(i2);
        Intrinsics.checkNotNullExpressionValue(firstDayInWeek, "firstDayInWeek");
        return new WeekData(firstDayInWeek, desiredStartDate, desiredEndDate);
    }

    public static final int getWeekIndex(LocalDate startDateAdjusted, LocalDate date) {
        Intrinsics.checkNotNullParameter(startDateAdjusted, "startDateAdjusted");
        Intrinsics.checkNotNullParameter(date, "date");
        return (int) ChronoUnit.WEEKS.between(startDateAdjusted, date);
    }

    public static final int getWeekIndicesCount(LocalDate startDateAdjusted, LocalDate endDateAdjusted) {
        Intrinsics.checkNotNullParameter(startDateAdjusted, "startDateAdjusted");
        Intrinsics.checkNotNullParameter(endDateAdjusted, "endDateAdjusted");
        return getWeekIndex(startDateAdjusted, endDateAdjusted) + 1;
    }
}
