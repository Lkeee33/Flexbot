package com.amazon.rabbit.android.calendar.internal.utils;

import java.util.Calendar;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarUtils {
    public static int getMonthDifference(Calendar calendar, Calendar calendar2) {
        return (calendar2.get(2) + ((calendar2.get(1) - calendar.get(1)) * (calendar.getMaximum(2) + 1))) - calendar.get(2);
    }
}
