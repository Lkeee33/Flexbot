package io.ktor.util.date;

import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateJvm.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DateJvmKt {
    private static final TimeZone GMT_TIMEZONE = TimeZone.getTimeZone("GMT");

    public static final GMTDate GMTDate(int i2, int i3, int i4, int i5, Month month, int i6) {
        Intrinsics.checkNotNullParameter(month, "month");
        Calendar calendar = Calendar.getInstance(GMT_TIMEZONE, Locale.ROOT);
        Intrinsics.checkNotNull(calendar);
        calendar.set(1, i6);
        calendar.set(2, month.ordinal());
        calendar.set(5, i5);
        calendar.set(11, i4);
        calendar.set(12, i3);
        calendar.set(13, i2);
        calendar.set(14, 0);
        return toDate(calendar, null);
    }

    public static final GMTDate GMTDate(Long l2) {
        Calendar calendar = Calendar.getInstance(GMT_TIMEZONE, Locale.ROOT);
        Intrinsics.checkNotNull(calendar);
        return toDate(calendar, l2);
    }

    public static /* synthetic */ GMTDate GMTDate$default(Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l2 = null;
        }
        return GMTDate(l2);
    }

    public static final long getTimeMillis() {
        return System.currentTimeMillis();
    }

    public static final GMTDate toDate(Calendar calendar, Long l2) {
        Intrinsics.checkNotNullParameter(calendar, "<this>");
        if (l2 != null) {
            calendar.setTimeInMillis(l2.longValue());
        }
        int i2 = calendar.get(16) + calendar.get(15);
        int i3 = calendar.get(13);
        int i4 = calendar.get(12);
        int i5 = calendar.get(11);
        int i6 = (calendar.get(7) + 5) % 7;
        WeekDay.INSTANCE.getClass();
        WeekDay weekDay = WeekDay.values()[i6];
        int i7 = calendar.get(5);
        int i8 = calendar.get(6);
        Month.Companion companion = Month.INSTANCE;
        int i9 = calendar.get(2);
        companion.getClass();
        return new GMTDate(i3, i4, i5, weekDay, i7, i8, Month.values()[i9], calendar.get(1), calendar.getTimeInMillis() + ((long) i2));
    }

    public static final Date toJvmDate(GMTDate gMTDate) {
        Intrinsics.checkNotNullParameter(gMTDate, "<this>");
        return new Date(gMTDate.timestamp);
    }
}
