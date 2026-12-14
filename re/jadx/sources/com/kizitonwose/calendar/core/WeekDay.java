package com.kizitonwose.calendar.core;

import androidx.compose.runtime.Immutable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.Serializable;
import java.time.LocalDate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeekDay.kt */
/* JADX INFO: loaded from: classes16.dex */
@Immutable
public final class WeekDay implements Serializable {
    public final LocalDate date;
    public final WeekDayPosition position;

    public WeekDay(LocalDate date, WeekDayPosition position) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(position, "position");
        this.date = date;
        this.position = position;
    }

    public static WeekDay copy$default(WeekDay weekDay, LocalDate date, WeekDayPosition position, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            date = weekDay.date;
        }
        if ((i2 & 2) != 0) {
            position = weekDay.position;
        }
        weekDay.getClass();
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(position, "position");
        return new WeekDay(date, position);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WeekDay)) {
            return false;
        }
        WeekDay weekDay = (WeekDay) obj;
        return Intrinsics.areEqual(this.date, weekDay.date) && this.position == weekDay.position;
    }

    public final int hashCode() {
        return this.position.hashCode() + (this.date.hashCode() * 31);
    }

    public final String toString() {
        return "WeekDay(date=" + this.date + ", position=" + this.position + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
