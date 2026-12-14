package com.kizitonwose.calendar.view.internal.weekcalendar;

import androidx.recyclerview.widget.RecyclerView;
import com.kizitonwose.calendar.view.MarginValues;
import com.kizitonwose.calendar.view.WeekCalendarView;
import com.kizitonwose.calendar.view.internal.CalendarLayoutManager;
import com.kizitonwose.calendar.view.internal.UtilsKt;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeekCalendarLayoutManager.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/kizitonwose/calendar/view/internal/weekcalendar/WeekCalendarLayoutManager;", "Lcom/kizitonwose/calendar/view/internal/CalendarLayoutManager;", "Ljava/time/LocalDate;", "view_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WeekCalendarLayoutManager extends CalendarLayoutManager<LocalDate, LocalDate> {
    public final WeekCalendarView calView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekCalendarLayoutManager(WeekCalendarView calView) {
        super(calView, 0);
        Intrinsics.checkNotNullParameter(calView, "calView");
        this.calView = calView;
    }

    @Override // com.kizitonwose.calendar.view.internal.CalendarLayoutManager
    public final int getDayTag(LocalDate localDate) {
        LocalDate data = localDate;
        Intrinsics.checkNotNullParameter(data, "data");
        return UtilsKt.dayTag(data);
    }

    @Override // com.kizitonwose.calendar.view.internal.CalendarLayoutManager
    public final MarginValues getItemMargins() {
        return this.calView.getWeekMargins();
    }

    @Override // com.kizitonwose.calendar.view.internal.CalendarLayoutManager
    public final int getaDayAdapterPosition(LocalDate localDate) {
        LocalDate data = localDate;
        Intrinsics.checkNotNullParameter(data, "data");
        RecyclerView.Adapter adapter = this.calView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.kizitonwose.calendar.view.internal.weekcalendar.WeekCalendarAdapter");
        return ((WeekCalendarAdapter) adapter).getAdapterPosition$view_release(data);
    }

    @Override // com.kizitonwose.calendar.view.internal.CalendarLayoutManager
    public final void notifyScrollListenerIfNeeded() {
        RecyclerView.Adapter adapter = this.calView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.kizitonwose.calendar.view.internal.weekcalendar.WeekCalendarAdapter");
        ((WeekCalendarAdapter) adapter).notifyWeekScrollListenerIfNeeded();
    }

    @Override // com.kizitonwose.calendar.view.internal.CalendarLayoutManager
    public final boolean scrollPaged() {
        return this.calView.getScrollPaged();
    }
}
