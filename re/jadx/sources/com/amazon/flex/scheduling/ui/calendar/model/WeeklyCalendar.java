package com.amazon.flex.scheduling.ui.calendar.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeeklyCalendar.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/ui/calendar/model/WeeklyCalendar;", "", "startDate", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDay;", "daysInCalendar", "", "<init>", "(Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDay;I)V", "getStartDate", "()Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDay;", "getDaysInCalendar", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WeeklyCalendar {
    public static final int $stable = 8;
    private final int daysInCalendar;
    private final CalendarDay startDate;

    public WeeklyCalendar(CalendarDay startDate, int i2) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        this.startDate = startDate;
        this.daysInCalendar = i2;
    }

    public static /* synthetic */ WeeklyCalendar copy$default(WeeklyCalendar weeklyCalendar, CalendarDay calendarDay, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            calendarDay = weeklyCalendar.startDate;
        }
        if ((i3 & 2) != 0) {
            i2 = weeklyCalendar.daysInCalendar;
        }
        return weeklyCalendar.copy(calendarDay, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CalendarDay getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDaysInCalendar() {
        return this.daysInCalendar;
    }

    public final WeeklyCalendar copy(CalendarDay startDate, int daysInCalendar) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        return new WeeklyCalendar(startDate, daysInCalendar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeeklyCalendar)) {
            return false;
        }
        WeeklyCalendar weeklyCalendar = (WeeklyCalendar) other;
        return Intrinsics.areEqual(this.startDate, weeklyCalendar.startDate) && this.daysInCalendar == weeklyCalendar.daysInCalendar;
    }

    public final int getDaysInCalendar() {
        return this.daysInCalendar;
    }

    public final CalendarDay getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return Integer.hashCode(this.daysInCalendar) + (this.startDate.hashCode() * 31);
    }

    public String toString() {
        return "WeeklyCalendar(startDate=" + this.startDate + ", daysInCalendar=" + this.daysInCalendar + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
