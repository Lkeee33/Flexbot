package com.amazon.rabbit.android.calendar.internal.model;

import com.amazon.rabbit.android.calendar.internal.utils.CalendarUtils;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes28.dex */
public final class CalendarDefinition implements Cloneable {
    public static final int SUPPORTED_MONTHS_PERIOD = 6;
    private Calendar mCalendar;
    private Calendar mEndCalendar;
    private Calendar mStartCalendar;

    public CalendarDefinition() {
        this(6);
    }

    public CalendarDefinition(int i2) {
        this(Calendar.getInstance(Locale.getDefault()), i2);
    }

    public CalendarDefinition(Calendar calendar, int i2) {
        this.mCalendar = (Calendar) calendar.clone();
        Calendar calendar2 = Calendar.getInstance(Locale.getDefault());
        this.mStartCalendar = calendar2;
        calendar2.set(this.mCalendar.get(1), this.mCalendar.get(2) - i2, 1, 0, 0, 0);
        Calendar calendar3 = Calendar.getInstance(Locale.getDefault());
        this.mEndCalendar = calendar3;
        calendar3.set(this.mCalendar.get(1), this.mCalendar.get(2) + i2 + 1, 1, 0, 0, 0);
    }

    public CalendarDefinition(Calendar calendar, Calendar calendar2, Calendar calendar3) {
        this.mCalendar = (Calendar) calendar.clone();
        this.mStartCalendar = (Calendar) calendar2.clone();
        this.mEndCalendar = (Calendar) calendar3.clone();
    }

    public void addMonth(int i2) {
        this.mCalendar.add(2, i2);
    }

    public boolean canAddMonth() {
        return compareBackward() > 1;
    }

    public boolean canSubtractMonth() {
        return compareForward() > 0;
    }

    public Object clone() {
        return new CalendarDefinition(this.mCalendar, this.mStartCalendar, this.mEndCalendar);
    }

    public int compareBackward() {
        return CalendarUtils.getMonthDifference(this.mCalendar, this.mEndCalendar);
    }

    public int compareForward() {
        return CalendarUtils.getMonthDifference(this.mStartCalendar, this.mCalendar);
    }

    public Calendar getCalendar() {
        return (Calendar) this.mCalendar.clone();
    }

    public String getCurrentMonthDisplayName() {
        return this.mCalendar.getDisplayName(2, 2, Locale.getDefault());
    }

    public Calendar getEndCalendar() {
        return (Calendar) this.mEndCalendar.clone();
    }

    public int getNumberOfMonths() {
        return CalendarUtils.getMonthDifference(this.mStartCalendar, this.mEndCalendar);
    }

    public Calendar getStartCalendar() {
        return (Calendar) this.mStartCalendar.clone();
    }

    public void setEndCalendar(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        this.mEndCalendar = calendar2;
        if (CalendarUtils.getMonthDifference(this.mCalendar, calendar2) < 0) {
            this.mCalendar.set(this.mEndCalendar.get(1), this.mEndCalendar.get(2), 1);
        }
    }

    public void setEndMonth(int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, i2);
        calendar.set(2, i3);
        calendar.set(5, 1);
        setEndCalendar(calendar);
    }

    public void setMonth(int i2, int i3) {
        this.mCalendar.set(1, i2);
        this.mCalendar.set(2, i3);
        this.mCalendar.set(5, 1);
    }

    public void setMonth(Calendar calendar) {
        this.mCalendar.set(1, calendar.get(1));
        this.mCalendar.set(2, calendar.get(2));
        this.mCalendar.set(5, 1);
    }

    public void setStartCalendar(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        this.mStartCalendar = calendar2;
        if (CalendarUtils.getMonthDifference(calendar2, this.mCalendar) < 0) {
            this.mCalendar.set(this.mStartCalendar.get(1), this.mStartCalendar.get(2), 1);
        }
    }

    public void setStartMonth(int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, i2);
        calendar.set(2, i3);
        calendar.set(5, 1);
        setStartCalendar(calendar);
    }
}
