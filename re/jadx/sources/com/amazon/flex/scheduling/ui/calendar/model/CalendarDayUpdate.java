package com.amazon.flex.scheduling.ui.calendar.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarDay.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayUpdate;", "", InquiryField.DateField.TYPE, "Ljava/time/LocalDate;", "state", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;", "<init>", "(Ljava/time/LocalDate;Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;)V", "getDate", "()Ljava/time/LocalDate;", "getState", "()Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CalendarDayUpdate {
    public static final int $stable = 8;
    private final LocalDate date;
    private final CalendarDayState state;

    public CalendarDayUpdate(LocalDate date, CalendarDayState state) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(state, "state");
        this.date = date;
        this.state = state;
    }

    public static /* synthetic */ CalendarDayUpdate copy$default(CalendarDayUpdate calendarDayUpdate, LocalDate localDate, CalendarDayState calendarDayState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            localDate = calendarDayUpdate.date;
        }
        if ((i2 & 2) != 0) {
            calendarDayState = calendarDayUpdate.state;
        }
        return calendarDayUpdate.copy(localDate, calendarDayState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CalendarDayState getState() {
        return this.state;
    }

    public final CalendarDayUpdate copy(LocalDate date, CalendarDayState state) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(state, "state");
        return new CalendarDayUpdate(date, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarDayUpdate)) {
            return false;
        }
        CalendarDayUpdate calendarDayUpdate = (CalendarDayUpdate) other;
        return Intrinsics.areEqual(this.date, calendarDayUpdate.date) && Intrinsics.areEqual(this.state, calendarDayUpdate.state);
    }

    public final LocalDate getDate() {
        return this.date;
    }

    public final CalendarDayState getState() {
        return this.state;
    }

    public int hashCode() {
        return this.state.hashCode() + (this.date.hashCode() * 31);
    }

    public String toString() {
        return "CalendarDayUpdate(date=" + this.date + ", state=" + this.state + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
