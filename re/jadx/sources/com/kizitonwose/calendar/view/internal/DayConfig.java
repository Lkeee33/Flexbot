package com.kizitonwose.calendar.view.internal;

import a.F$$ExternalSyntheticOutline0;
import androidx.annotation.LayoutRes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.kizitonwose.calendar.view.Binder;
import com.kizitonwose.calendar.view.DaySize;
import com.kizitonwose.calendar.view.ViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DayHolder.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class DayConfig<Day> {
    public final Binder<Day, ViewContainer> dayBinder;
    public final DaySize daySize;
    public final int dayViewRes;

    public DayConfig(DaySize daySize, @LayoutRes int i2, Binder<Day, ViewContainer> dayBinder) {
        Intrinsics.checkNotNullParameter(daySize, "daySize");
        Intrinsics.checkNotNullParameter(dayBinder, "dayBinder");
        this.daySize = daySize;
        this.dayViewRes = i2;
        this.dayBinder = dayBinder;
    }

    public static DayConfig copy$default(DayConfig dayConfig, DaySize daySize, int i2, Binder dayBinder, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            daySize = dayConfig.daySize;
        }
        if ((i3 & 2) != 0) {
            i2 = dayConfig.dayViewRes;
        }
        if ((i3 & 4) != 0) {
            dayBinder = dayConfig.dayBinder;
        }
        dayConfig.getClass();
        Intrinsics.checkNotNullParameter(daySize, "daySize");
        Intrinsics.checkNotNullParameter(dayBinder, "dayBinder");
        return new DayConfig(daySize, i2, dayBinder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DayConfig)) {
            return false;
        }
        DayConfig dayConfig = (DayConfig) obj;
        return this.daySize == dayConfig.daySize && this.dayViewRes == dayConfig.dayViewRes && Intrinsics.areEqual(this.dayBinder, dayConfig.dayBinder);
    }

    public final int hashCode() {
        return this.dayBinder.hashCode() + F$$ExternalSyntheticOutline0.m(this.dayViewRes, this.daySize.hashCode() * 31, 31);
    }

    public final String toString() {
        return "DayConfig(daySize=" + this.daySize + ", dayViewRes=" + this.dayViewRes + ", dayBinder=" + this.dayBinder + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
