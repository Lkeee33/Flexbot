package io.ktor.util.date;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Date.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class GMTDate implements Comparable<GMTDate> {
    public static final Companion Companion = new Companion(0);
    private static final GMTDate START = DateJvmKt.GMTDate(0L);
    public final int dayOfMonth;
    public final WeekDay dayOfWeek;
    public final int dayOfYear;
    public final int hours;
    public final int minutes;
    public final Month month;
    public final int seconds;
    public final long timestamp;
    public final int year;

    /* JADX INFO: compiled from: Date.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/util/date/GMTDate$Companion;", "", "<init>", "()V", "ktor-utils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public GMTDate(int i2, int i3, int i4, WeekDay dayOfWeek, int i5, int i6, Month month, int i7, long j2) {
        Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
        Intrinsics.checkNotNullParameter(month, "month");
        this.seconds = i2;
        this.minutes = i3;
        this.hours = i4;
        this.dayOfWeek = dayOfWeek;
        this.dayOfMonth = i5;
        this.dayOfYear = i6;
        this.month = month;
        this.year = i7;
        this.timestamp = j2;
    }

    public static GMTDate copy$default(GMTDate gMTDate, int i2, int i3, int i4, WeekDay dayOfWeek, int i5, int i6, Month month, int i7, long j2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = gMTDate.seconds;
        }
        if ((i8 & 2) != 0) {
            i3 = gMTDate.minutes;
        }
        if ((i8 & 4) != 0) {
            i4 = gMTDate.hours;
        }
        if ((i8 & 8) != 0) {
            dayOfWeek = gMTDate.dayOfWeek;
        }
        if ((i8 & 16) != 0) {
            i5 = gMTDate.dayOfMonth;
        }
        if ((i8 & 32) != 0) {
            i6 = gMTDate.dayOfYear;
        }
        if ((i8 & 64) != 0) {
            month = gMTDate.month;
        }
        if ((i8 & 128) != 0) {
            i7 = gMTDate.year;
        }
        if ((i8 & 256) != 0) {
            j2 = gMTDate.timestamp;
        }
        long j3 = j2;
        gMTDate.getClass();
        Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
        Intrinsics.checkNotNullParameter(month, "month");
        int i9 = i7;
        int i10 = i6;
        Month month2 = month;
        int i11 = i5;
        int i12 = i4;
        return new GMTDate(i2, i3, i12, dayOfWeek, i11, i10, month2, i9, j3);
    }

    @Override // java.lang.Comparable
    public final int compareTo(GMTDate gMTDate) {
        GMTDate other = gMTDate;
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(this.timestamp, other.timestamp);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GMTDate)) {
            return false;
        }
        GMTDate gMTDate = (GMTDate) obj;
        return this.seconds == gMTDate.seconds && this.minutes == gMTDate.minutes && this.hours == gMTDate.hours && this.dayOfWeek == gMTDate.dayOfWeek && this.dayOfMonth == gMTDate.dayOfMonth && this.dayOfYear == gMTDate.dayOfYear && this.month == gMTDate.month && this.year == gMTDate.year && this.timestamp == gMTDate.timestamp;
    }

    public final int hashCode() {
        return Long.hashCode(this.timestamp) + F$$ExternalSyntheticOutline0.m(this.year, (this.month.hashCode() + F$$ExternalSyntheticOutline0.m(this.dayOfYear, F$$ExternalSyntheticOutline0.m(this.dayOfMonth, (this.dayOfWeek.hashCode() + F$$ExternalSyntheticOutline0.m(this.hours, F$$ExternalSyntheticOutline0.m(this.minutes, Integer.hashCode(this.seconds) * 31, 31), 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GMTDate(seconds=");
        sb.append(this.seconds);
        sb.append(", minutes=");
        sb.append(this.minutes);
        sb.append(", hours=");
        sb.append(this.hours);
        sb.append(", dayOfWeek=");
        sb.append(this.dayOfWeek);
        sb.append(", dayOfMonth=");
        sb.append(this.dayOfMonth);
        sb.append(", dayOfYear=");
        sb.append(this.dayOfYear);
        sb.append(", month=");
        sb.append(this.month);
        sb.append(", year=");
        sb.append(this.year);
        sb.append(", timestamp=");
        return BackEventCompat$$ExternalSyntheticOutline3.m(sb, this.timestamp, ')');
    }
}
