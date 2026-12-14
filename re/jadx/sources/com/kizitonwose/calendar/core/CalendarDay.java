package com.kizitonwose.calendar.core;

import androidx.compose.runtime.Immutable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.Serializable;
import java.time.LocalDate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarDay.kt */
/* JADX INFO: loaded from: classes16.dex */
@Immutable
public final class CalendarDay implements Serializable {
    public final LocalDate date;
    public final DayPosition position;

    public CalendarDay(LocalDate date, DayPosition position) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(position, "position");
        this.date = date;
        this.position = position;
    }

    public static CalendarDay copy$default(CalendarDay calendarDay, LocalDate date, DayPosition position, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            date = calendarDay.date;
        }
        if ((i2 & 2) != 0) {
            position = calendarDay.position;
        }
        calendarDay.getClass();
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(position, "position");
        return new CalendarDay(date, position);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarDay)) {
            return false;
        }
        CalendarDay calendarDay = (CalendarDay) obj;
        return Intrinsics.areEqual(this.date, calendarDay.date) && this.position == calendarDay.position;
    }

    public final int hashCode() {
        return this.position.hashCode() + (this.date.hashCode() * 31);
    }

    public final String toString() {
        return "CalendarDay(date=" + this.date + ", position=" + this.position + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
