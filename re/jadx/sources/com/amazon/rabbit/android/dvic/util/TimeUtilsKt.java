package com.amazon.rabbit.android.dvic.util;

import androidx.exifinterface.media.ExifInterface;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: TimeUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0019\u0010\u0006\u001a\u00020\u0007\"\b\b\u0000\u0010\b*\u00020\t*\u0002H\b¢\u0006\u0002\u0010\n\u001a\u0019\u0010\u000b\u001a\u00020\u0003\"\b\b\u0000\u0010\b*\u00020\t*\u0002H\b¢\u0006\u0002\u0010\f\u001a\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"MILLISECONDS_IN_SECOND", "", "SECONDS_IN_MILLISECOND", "", "SECONDS_IN_MINUTE", "SECONDS_IN_HOUR", "secondsToMilliseconds", "", ExifInterface.GPS_DIRECTION_TRUE, "", "(Ljava/lang/Number;)J", "millisecondsToSeconds", "(Ljava/lang/Number;)D", "formatElapsedMmSs", "", "elapsedMillis", "RabbitDriverToVehicle-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeUtilsKt {
    public static final int MILLISECONDS_IN_SECOND = 1000;
    private static final int SECONDS_IN_HOUR = 3600;
    public static final double SECONDS_IN_MILLISECOND = 0.001d;
    private static final int SECONDS_IN_MINUTE = 60;

    public static final String formatElapsedMmSs(long j2) {
        long jMax = Math.max(0L, j2) / ((long) 1000);
        long j3 = 3600;
        long j4 = jMax / j3;
        long j5 = 60;
        long j6 = (jMax % j3) / j5;
        long j7 = jMax % j5;
        if (j4 > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            return UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{Long.valueOf(j4), Long.valueOf(j6), Long.valueOf(j7)}, 3, Locale.US, "%d:%02d:%02d", "format(...)");
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        return UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{Long.valueOf(j6), Long.valueOf(j7)}, 2, Locale.US, "%02d:%02d", "format(...)");
    }

    public static final <T extends Number> double millisecondsToSeconds(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return t2.doubleValue() * 0.001d;
    }

    public static final <T extends Number> long secondsToMilliseconds(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return t2.longValue() * ((long) 1000);
    }
}
