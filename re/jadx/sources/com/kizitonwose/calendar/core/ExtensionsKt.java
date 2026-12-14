package com.kizitonwose.calendar.core;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.WeekFields;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class ExtensionsKt {
    public static final LocalDate atStartOfMonth(YearMonth yearMonth) {
        Intrinsics.checkNotNullParameter(yearMonth, "<this>");
        LocalDate localDateAtDay = yearMonth.atDay(1);
        Intrinsics.checkNotNullExpressionValue(localDateAtDay, "this.atDay(1)");
        return localDateAtDay;
    }

    public static final List<DayOfWeek> daysOfWeek() {
        return daysOfWeek$default(null, 1, null);
    }

    public static final List<DayOfWeek> daysOfWeek(DayOfWeek firstDayOfWeek) {
        Intrinsics.checkNotNullParameter(firstDayOfWeek, "firstDayOfWeek");
        int iOrdinal = 7 - firstDayOfWeek.ordinal();
        DayOfWeek[] dayOfWeekArrValues = DayOfWeek.values();
        return CollectionsKt___CollectionsKt.plus((Collection) ArraysKt___ArraysKt.takeLast(dayOfWeekArrValues, iOrdinal), (Iterable) ArraysKt___ArraysKt.dropLast(dayOfWeekArrValues, iOrdinal));
    }

    public static /* synthetic */ List daysOfWeek$default(DayOfWeek dayOfWeek, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dayOfWeek = firstDayOfWeekFromLocale();
        }
        return daysOfWeek(dayOfWeek);
    }

    public static final DayOfWeek firstDayOfWeekFromLocale() {
        DayOfWeek firstDayOfWeek = WeekFields.of(Locale.getDefault()).getFirstDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(firstDayOfWeek, "of(Locale.getDefault()).firstDayOfWeek");
        return firstDayOfWeek;
    }

    public static final YearMonth getNextMonth(YearMonth yearMonth) {
        Intrinsics.checkNotNullParameter(yearMonth, "<this>");
        YearMonth yearMonthPlusMonths = yearMonth.plusMonths(1L);
        Intrinsics.checkNotNullExpressionValue(yearMonthPlusMonths, "this.plusMonths(1)");
        return yearMonthPlusMonths;
    }

    public static final YearMonth getPreviousMonth(YearMonth yearMonth) {
        Intrinsics.checkNotNullParameter(yearMonth, "<this>");
        YearMonth yearMonthMinusMonths = yearMonth.minusMonths(1L);
        Intrinsics.checkNotNullExpressionValue(yearMonthMinusMonths, "this.minusMonths(1)");
        return yearMonthMinusMonths;
    }

    public static final YearMonth getYearMonth(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        YearMonth yearMonthOf = YearMonth.of(localDate.getYear(), localDate.getMonth());
        Intrinsics.checkNotNullExpressionValue(yearMonthOf, "of(year, month)");
        return yearMonthOf;
    }
}
