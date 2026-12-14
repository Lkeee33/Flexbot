package com.amazon.rabbit.android.shared.data.workschedule.model;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.omwbuseyservice.types.Day;
import com.amazon.rabbit.android.data.commonModels.TimeOfDay;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes11.dex */
public class AvailableRange implements Comparable<AvailableRange> {
    private static final int MINIMUM_BLOCK_LENGTH = 30;
    public final DayOfWeek day;
    public TimeOfDay endTime;
    private boolean isValid;
    private boolean showAvailableRange = false;
    public TimeOfDay startTime;

    public AvailableRange(DayOfWeek dayOfWeek, TimeOfDay timeOfDay, TimeOfDay timeOfDay2) {
        this.day = (DayOfWeek) Preconditions.checkNotNull(dayOfWeek, "day cannot be null");
        this.startTime = timeOfDay;
        this.endTime = timeOfDay2;
        validate();
        adjustEndTimeForEndOfDay();
    }

    private void adjustEndTimeForEndOfDay() {
        TimeOfDay timeOfDay;
        TimeOfDay timeOfDay2 = this.startTime;
        if (timeOfDay2 == null || (timeOfDay = this.endTime) == null) {
            return;
        }
        if ((timeOfDay2.isAfter(timeOfDay) || this.startTime.equals(TimeOfDay.MIDNIGHT)) && this.endTime.equals(TimeOfDay.MIDNIGHT)) {
            this.endTime = TimeOfDay.EOD;
        }
    }

    private boolean checkTimeIntervalLength() {
        return this.endTime.getMinuteOfDay() - this.startTime.getMinuteOfDay() >= 30;
    }

    public static AvailableRange translateFromServiceModel(com.amazon.omwbuseyservice.AvailableRange availableRange) {
        DayOfWeek dayOfWeekValueOf = DayOfWeek.valueOf(availableRange.day.getValue());
        com.amazon.omwbuseyservice.TimeOfDay timeOfDay = availableRange.startTime;
        TimeOfDay timeOfDay2 = new TimeOfDay(timeOfDay.hourOfDay, timeOfDay.minuteOfHour);
        com.amazon.omwbuseyservice.TimeOfDay timeOfDay3 = availableRange.endTime;
        return new AvailableRange(dayOfWeekValueOf, timeOfDay2, new TimeOfDay(timeOfDay3.hourOfDay, timeOfDay3.minuteOfHour));
    }

    public static com.amazon.omwbuseyservice.AvailableRange translateToServiceModel(AvailableRange availableRange) {
        com.amazon.omwbuseyservice.AvailableRange.Builder builder = new com.amazon.omwbuseyservice.AvailableRange.Builder();
        builder.day = Day.forValue(availableRange.day.toString());
        com.amazon.omwbuseyservice.TimeOfDay.Builder builder2 = new com.amazon.omwbuseyservice.TimeOfDay.Builder();
        builder2.hourOfDay = Integer.valueOf(availableRange.startTime.hourOfDay);
        builder2.minuteOfHour = Integer.valueOf(availableRange.startTime.minuteOfHour);
        builder.startTime = builder2.build();
        com.amazon.omwbuseyservice.TimeOfDay.Builder builder3 = new com.amazon.omwbuseyservice.TimeOfDay.Builder();
        builder3.hourOfDay = Integer.valueOf(availableRange.endTime.hourOfDay);
        builder3.minuteOfHour = Integer.valueOf(availableRange.endTime.minuteOfHour);
        builder.endTime = builder3.build();
        return builder.build();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof AvailableRange;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull AvailableRange availableRange) {
        TimeOfDay timeOfDay = this.startTime;
        if (timeOfDay == null && availableRange.startTime == null) {
            return 0;
        }
        if (timeOfDay == null) {
            return -1;
        }
        if (availableRange.startTime == null) {
            return 1;
        }
        return timeOfDay.compareTo(availableRange.getStartTime());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AvailableRange)) {
            return false;
        }
        AvailableRange availableRange = (AvailableRange) obj;
        if (!availableRange.canEqual(this) || getIsValid() != availableRange.getIsValid() || this.showAvailableRange != availableRange.showAvailableRange) {
            return false;
        }
        DayOfWeek dayOfWeek = this.day;
        DayOfWeek dayOfWeek2 = availableRange.day;
        if (dayOfWeek != null ? !dayOfWeek.equals(dayOfWeek2) : dayOfWeek2 != null) {
            return false;
        }
        TimeOfDay startTime = getStartTime();
        TimeOfDay startTime2 = availableRange.getStartTime();
        if (startTime != null ? !startTime.equals(startTime2) : startTime2 != null) {
            return false;
        }
        TimeOfDay endTime = getEndTime();
        TimeOfDay endTime2 = availableRange.getEndTime();
        return endTime != null ? endTime.equals(endTime2) : endTime2 == null;
    }

    public TimeOfDay getEndTime() {
        return this.endTime;
    }

    public boolean getIsValid() {
        return this.isValid;
    }

    public TimeOfDay getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int i2 = (((getIsValid() ? 79 : 97) + 59) * 59) + (this.showAvailableRange ? 79 : 97);
        DayOfWeek dayOfWeek = this.day;
        int iHashCode = (i2 * 59) + (dayOfWeek == null ? 43 : dayOfWeek.hashCode());
        TimeOfDay startTime = getStartTime();
        int i3 = iHashCode * 59;
        int iHashCode2 = startTime == null ? 43 : startTime.hashCode();
        TimeOfDay endTime = getEndTime();
        return ((i3 + iHashCode2) * 59) + (endTime != null ? endTime.hashCode() : 43);
    }

    public void setEndTime(TimeOfDay timeOfDay) {
        this.endTime = timeOfDay;
        validate();
        adjustEndTimeForEndOfDay();
    }

    public void setShowAvailableRange(boolean z2) {
        this.showAvailableRange = z2;
    }

    public void setStartTime(TimeOfDay timeOfDay) {
        this.startTime = timeOfDay;
        validate();
        adjustEndTimeForEndOfDay();
    }

    public boolean show() {
        return this.showAvailableRange;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AvailableRange(day=");
        sb.append(this.day);
        sb.append(", startTime=");
        sb.append(getStartTime());
        sb.append(", endTime=");
        sb.append(getEndTime());
        sb.append(", isValid=");
        sb.append(getIsValid());
        sb.append(", showAvailableRange=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.showAvailableRange, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public void validate() {
        this.isValid = (this.startTime == null || this.endTime == null || !checkTimeIntervalLength()) ? false : true;
    }

    public void validate(AvailableRange availableRange) {
        validate();
        availableRange.validate();
        if (this.isValid && availableRange.isValid) {
            if (this.startTime.isBefore(availableRange.endTime) || this.startTime.equals(availableRange.endTime)) {
                availableRange.isValid = false;
                this.isValid = false;
            }
        }
    }
}
