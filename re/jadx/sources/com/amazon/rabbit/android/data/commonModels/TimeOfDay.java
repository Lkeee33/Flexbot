package com.amazon.rabbit.android.data.commonModels;

import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Preconditions;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.joda.time.LocalTime;

/* JADX INFO: loaded from: classes3.dex */
public class TimeOfDay implements Comparable<TimeOfDay> {
    private static final int HOURS_PER_DAY = 24;
    private static final int MINUTES_PER_HOUR = 60;
    public final int hourOfDay;
    public final int minuteOfHour;
    public static final TimeOfDay MIDNIGHT = new TimeOfDay(0, 0);
    public static final TimeOfDay EOD = new TimeOfDay(24, 0);

    public TimeOfDay(int i2) {
        this(i2 / 60, i2 % 60);
    }

    public TimeOfDay(int i2, int i3) {
        Preconditions.checkArgument(i2 >= 0 && i2 <= 24, "hourOfDay must be between 0 and 24");
        Preconditions.checkArgument(i3 >= 0 && i3 < 60, "minuteOfHour must be between 0 and 59");
        Preconditions.checkArgument(i2 < 24 || i3 == 0, "must not be after EOD");
        this.hourOfDay = i2;
        this.minuteOfHour = i3;
    }

    public static TimeOfDay fromDateTime(DateTime dateTime) {
        return fromLocalTime(dateTime.toLocalTime());
    }

    public static TimeOfDay fromLocalTime(LocalTime localTime) {
        return new TimeOfDay(localTime.getHourOfDay(), localTime.getMinuteOfHour());
    }

    public boolean canEqual(Object obj) {
        return obj instanceof TimeOfDay;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull TimeOfDay timeOfDay) {
        int i2 = this.hourOfDay;
        int i3 = timeOfDay.hourOfDay;
        return i2 == i3 ? this.minuteOfHour - timeOfDay.minuteOfHour : i2 - i3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimeOfDay)) {
            return false;
        }
        TimeOfDay timeOfDay = (TimeOfDay) obj;
        return timeOfDay.canEqual(this) && this.hourOfDay == timeOfDay.hourOfDay && this.minuteOfHour == timeOfDay.minuteOfHour;
    }

    public int getMinuteOfDay() {
        return (this.hourOfDay * 60) + this.minuteOfHour;
    }

    public int hashCode() {
        return ((this.hourOfDay + 59) * 59) + this.minuteOfHour;
    }

    public boolean isAfter(TimeOfDay timeOfDay) {
        return compareTo(timeOfDay) > 0;
    }

    public boolean isBefore(TimeOfDay timeOfDay) {
        return compareTo(timeOfDay) < 0;
    }

    public DateTime toDateTimeForDay(LocalDate localDate) {
        return equals(EOD) ? localDate.plusDays(1).toDateTimeAtStartOfDay() : localDate.toDateTimeAtStartOfDay().withHourOfDay(this.hourOfDay).withMinuteOfHour(this.minuteOfHour);
    }

    public LocalTime toLocalTime() {
        return this.hourOfDay == 24 ? LocalTime.MIDNIGHT : new LocalTime(this.hourOfDay, this.minuteOfHour);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TimeOfDay(hourOfDay=");
        sb.append(this.hourOfDay);
        sb.append(", minuteOfHour=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.minuteOfHour, sb);
    }
}
