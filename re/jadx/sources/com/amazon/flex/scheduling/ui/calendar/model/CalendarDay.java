package com.amazon.flex.scheduling.ui.calendar.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarDay.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u0010\u001a\u00020\u0007H\u0096\u0080\u0004J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDay;", "", "localDate", "Ljava/time/LocalDate;", "state", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;", "weekPosition", "", "<init>", "(Ljava/time/LocalDate;Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;I)V", "getLocalDate", "()Ljava/time/LocalDate;", "getState", "()Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;", "getWeekPosition", "()I", "hashCode", "equals", "", "other", "component1", "component2", "component3", "copy", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CalendarDay {
    public static final int $stable = 8;
    private final LocalDate localDate;
    private final CalendarDayState state;
    private final int weekPosition;

    public CalendarDay(LocalDate localDate, CalendarDayState state, int i2) {
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        Intrinsics.checkNotNullParameter(state, "state");
        this.localDate = localDate;
        this.state = state;
        this.weekPosition = i2;
    }

    public /* synthetic */ CalendarDay(LocalDate localDate, CalendarDayState calendarDayState, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(localDate, (i3 & 2) != 0 ? CalendarDayState.Unavailable.INSTANCE : calendarDayState, (i3 & 4) != 0 ? -1 : i2);
    }

    public static /* synthetic */ CalendarDay copy$default(CalendarDay calendarDay, LocalDate localDate, CalendarDayState calendarDayState, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            localDate = calendarDay.localDate;
        }
        if ((i3 & 2) != 0) {
            calendarDayState = calendarDay.state;
        }
        if ((i3 & 4) != 0) {
            i2 = calendarDay.weekPosition;
        }
        return calendarDay.copy(localDate, calendarDayState, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getLocalDate() {
        return this.localDate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CalendarDayState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWeekPosition() {
        return this.weekPosition;
    }

    public final CalendarDay copy(LocalDate localDate, CalendarDayState state, int weekPosition) {
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        Intrinsics.checkNotNullParameter(state, "state");
        return new CalendarDay(localDate, state, weekPosition);
    }

    public boolean equals(Object other) {
        if (other instanceof CalendarDay) {
            return Intrinsics.areEqual(this.localDate, ((CalendarDay) other).localDate);
        }
        return false;
    }

    public final LocalDate getLocalDate() {
        return this.localDate;
    }

    public final CalendarDayState getState() {
        return this.state;
    }

    public final int getWeekPosition() {
        return this.weekPosition;
    }

    public int hashCode() {
        return this.localDate.hashCode();
    }

    public String toString() {
        LocalDate localDate = this.localDate;
        CalendarDayState calendarDayState = this.state;
        int i2 = this.weekPosition;
        StringBuilder sb = new StringBuilder("CalendarDay(localDate=");
        sb.append(localDate);
        sb.append(", state=");
        sb.append(calendarDayState);
        sb.append(", weekPosition=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i2, sb);
    }
}
