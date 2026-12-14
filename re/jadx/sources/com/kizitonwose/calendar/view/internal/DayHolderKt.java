package com.kizitonwose.calendar.view.internal;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.kizitonwose.calendar.core.CalendarDay;
import com.kizitonwose.calendar.core.WeekDay;
import java.time.LocalDate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DayHolder.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class DayHolderKt {
    public static final LinearLayout.LayoutParams DayLinearLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LinearLayout.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LinearLayout.LayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalDate findDate(Object obj) {
        if (obj instanceof CalendarDay) {
            return ((CalendarDay) obj).date;
        }
        if (obj instanceof WeekDay) {
            return ((WeekDay) obj).date;
        }
        throw new IllegalArgumentException(PendingValue$$ExternalSyntheticOutline0.m(obj, "Invalid day type: "));
    }
}
