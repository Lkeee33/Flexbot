package com.kizitonwose.calendar.view.internal;

import android.widget.LinearLayout;
import com.kizitonwose.calendar.view.DaySize;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeekHolder.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class WeekHolder<Day> {
    public final ArrayList dayHolders;
    public final DaySize daySize;
    public LinearLayout weekContainer;

    public WeekHolder(DaySize daySize, ArrayList dayHolders) {
        Intrinsics.checkNotNullParameter(daySize, "daySize");
        Intrinsics.checkNotNullParameter(dayHolders, "dayHolders");
        this.daySize = daySize;
        this.dayHolders = dayHolders;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bindWeekView(List<? extends Day> daysOfWeek) {
        Intrinsics.checkNotNullParameter(daysOfWeek, "daysOfWeek");
        LinearLayout linearLayout = this.weekContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekContainer");
            linearLayout = null;
        }
        int i2 = 0;
        linearLayout.setVisibility(daysOfWeek.isEmpty() ? 8 : 0);
        for (Object obj : daysOfWeek) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((DayHolder) this.dayHolders.get(i2)).bindDayView(obj);
            i2 = i3;
        }
    }

    public final boolean reloadDay(Serializable serializable) {
        ArrayList<DayHolder> arrayList = this.dayHolders;
        if (arrayList.isEmpty()) {
            return false;
        }
        for (DayHolder dayHolder : arrayList) {
            if (Intrinsics.areEqual(serializable, dayHolder.day)) {
                dayHolder.bindDayView(serializable);
                return true;
            }
        }
        return false;
    }
}
