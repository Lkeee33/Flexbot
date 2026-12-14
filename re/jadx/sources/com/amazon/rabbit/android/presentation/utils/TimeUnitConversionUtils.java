package com.amazon.rabbit.android.presentation.utils;

import androidx.annotation.NonNull;
import org.joda.time.LocalTime;

/* JADX INFO: loaded from: classes27.dex */
public final class TimeUnitConversionUtils {
    private TimeUnitConversionUtils() {
    }

    public static short localTimeToMinutes(@NonNull LocalTime localTime) {
        return (short) (localTime.getMinuteOfHour() + (localTime.getHourOfDay() * 60));
    }

    public static LocalTime minutesToLocalTime(short s2) {
        return new LocalTime(s2 / 60, s2 % 60);
    }
}
