package com.amazon.rabbit.android.data.ptrs.model.trlocation;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public enum DayOfWeek {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    public static DayOfWeek fromJodaDayOfWeek(int i2) {
        return values()[i2 - 1];
    }

    public static DayOfWeek fromString(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 3) {
            throw new IllegalArgumentException("Invalid day of week string!");
        }
        String upperCase = str.substring(0, 3).toUpperCase();
        DayOfWeek[] dayOfWeekArrValues = values();
        for (int i2 = 0; i2 < dayOfWeekArrValues.length; i2++) {
            if (dayOfWeekArrValues[i2].name().toUpperCase().startsWith(upperCase)) {
                return dayOfWeekArrValues[i2];
            }
        }
        throw new IllegalArgumentException("Invalid day of week string!");
    }

    public static int toJodaDayOfWeek(DayOfWeek dayOfWeek) {
        return dayOfWeek.ordinal() + 1;
    }
}
