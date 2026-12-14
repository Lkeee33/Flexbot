package com.amazon.rabbit.android.shared.data.workschedule.model;

import android.content.Context;
import com.amazon.rabbit.android.shared.R;
import java.util.Calendar;
import org.joda.time.LocalDate;

/* JADX INFO: loaded from: classes11.dex */
public enum DayOfWeek {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    public static DayOfWeek fromCalendar(Calendar calendar) {
        int length = calendar.get(7) - 1;
        if (length == 0) {
            length = values().length;
        }
        return of(length);
    }

    public static DayOfWeek fromLocalDate(LocalDate localDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(localDate.getYear(), localDate.getMonthOfYear() - 1, localDate.getDayOfMonth());
        return fromCalendar(calendar);
    }

    public static DayOfWeek getFirstDayOfWeek() {
        int firstDayOfWeek = Calendar.getInstance().getFirstDayOfWeek() - 1;
        if (firstDayOfWeek == 0) {
            firstDayOfWeek = values().length;
        }
        return of(firstDayOfWeek);
    }

    public static DayOfWeek of(int i2) throws IllegalArgumentException {
        DayOfWeek[] dayOfWeekArrValues = values();
        if (i2 < 1 || i2 > dayOfWeekArrValues.length) {
            throw new IllegalArgumentException("Day of week must be between 1 and 7.");
        }
        return dayOfWeekArrValues[i2 - 1];
    }

    public String getPluralString(Context context) {
        return context.getResources().getStringArray(R.array.plural_days)[ordinal()];
    }

    public int getValue() {
        return ordinal() + 1;
    }
}
