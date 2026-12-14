package com.amazon.rabbit.lapin.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateUtils.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/lapin/utils/DateUtils;", "", "<init>", "()V", "TIME_FORMATTER", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "ISO_DATETIME_FORMAT", "parseDate", "Ljava/time/ZonedDateTime;", "dateStr", "", "parseTime", "Ljava/time/LocalTime;", "timeStr", "parsedDateWithUTCTimeZoneAsLocalTimeZone", "isoDateString", "localTimeMillis", "", "instant", "Ljava/time/Instant;", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DateUtils {
    public static final DateUtils INSTANCE = new DateUtils();
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter ISO_DATETIME_FORMAT = DateTimeFormatter.ISO_DATE_TIME;
    public static final int $stable = 8;

    private DateUtils() {
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.time.ZonedDateTime] */
    private final ZonedDateTime parsedDateWithUTCTimeZoneAsLocalTimeZone(Instant instant) {
        ?? WithZoneSameLocal = ZonedDateTime.ofInstant(instant, ZoneId.of("UTC")).withZoneSameLocal(ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(WithZoneSameLocal, "withZoneSameLocal(...)");
        return WithZoneSameLocal;
    }

    public final ZonedDateTime parseDate(String dateStr) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        ZonedDateTime zonedDateTime = ZonedDateTime.parse(dateStr, ISO_DATETIME_FORMAT);
        Intrinsics.checkNotNullExpressionValue(zonedDateTime, "parse(...)");
        return zonedDateTime;
    }

    public final LocalTime parseTime(String timeStr) {
        Intrinsics.checkNotNullParameter(timeStr, "timeStr");
        LocalTime localTime = LocalTime.parse(timeStr, TIME_FORMATTER);
        Intrinsics.checkNotNullExpressionValue(localTime, "parse(...)");
        return localTime;
    }

    public final ZonedDateTime parsedDateWithUTCTimeZoneAsLocalTimeZone(long localTimeMillis) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(localTimeMillis);
        Intrinsics.checkNotNull(instantOfEpochMilli);
        return parsedDateWithUTCTimeZoneAsLocalTimeZone(instantOfEpochMilli);
    }

    public final ZonedDateTime parsedDateWithUTCTimeZoneAsLocalTimeZone(String isoDateString) {
        Intrinsics.checkNotNullParameter(isoDateString, "isoDateString");
        Instant instant = ZonedDateTime.parse(isoDateString, ISO_DATETIME_FORMAT).toInstant();
        Intrinsics.checkNotNullExpressionValue(instant, "toInstant(...)");
        return parsedDateWithUTCTimeZoneAsLocalTimeZone(instant);
    }
}
