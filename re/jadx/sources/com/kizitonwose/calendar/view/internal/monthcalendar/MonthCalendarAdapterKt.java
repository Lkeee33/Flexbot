package com.kizitonwose.calendar.view.internal.monthcalendar;

import com.kizitonwose.calendar.core.CalendarDay;
import com.kizitonwose.calendar.core.DayPosition;
import com.kizitonwose.calendar.core.ExtensionsKt;
import java.time.LocalDate;
import java.time.YearMonth;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonthCalendarAdapter.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class MonthCalendarAdapterKt {

    /* JADX INFO: compiled from: MonthCalendarAdapter.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DayPosition.values().length];
            try {
                iArr[DayPosition.InDate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DayPosition.MonthDate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DayPosition.OutDate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final YearMonth getPositionYearMonth(CalendarDay calendarDay) {
        Intrinsics.checkNotNullParameter(calendarDay, "<this>");
        DayPosition dayPosition = calendarDay.position;
        LocalDate localDate = calendarDay.date;
        int i2 = WhenMappings.$EnumSwitchMapping$0[dayPosition.ordinal()];
        if (i2 == 1) {
            return ExtensionsKt.getNextMonth(ExtensionsKt.getYearMonth(localDate));
        }
        if (i2 == 2) {
            return ExtensionsKt.getYearMonth(localDate);
        }
        if (i2 == 3) {
            return ExtensionsKt.getPreviousMonth(ExtensionsKt.getYearMonth(localDate));
        }
        throw new NoWhenBranchMatchedException();
    }
}
