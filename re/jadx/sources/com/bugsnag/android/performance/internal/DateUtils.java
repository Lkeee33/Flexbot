package com.bugsnag.android.performance.internal;

import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateUtils.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000!\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/bugsnag/android/performance/internal/DateUtils;", "", "<init>", "()V", "Ljava/util/Date;", InquiryField.DateField.TYPE, "", "toIso8601", "(Ljava/util/Date;)Ljava/lang/String;", "fromIso8601", "(Ljava/lang/String;)Ljava/util/Date;", "com/bugsnag/android/performance/internal/DateUtils$iso8601Holder$1", "iso8601Holder", "Lcom/bugsnag/android/performance/internal/DateUtils$iso8601Holder$1;", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DateUtils {
    public static final DateUtils INSTANCE = new DateUtils();
    private static final DateUtils$iso8601Holder$1 iso8601Holder = new ThreadLocal<DateFormat>() { // from class: com.bugsnag.android.performance.internal.DateUtils$iso8601Holder$1
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(com.amazonaws.util.DateUtils.ISO8601_DATE_PATTERN, Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    };

    private DateUtils() {
    }

    @JvmStatic
    public static final Date fromIso8601(String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        try {
            INSTANCE.getClass();
            DateFormat dateFormat = iso8601Holder.get();
            if (dateFormat == null) {
                throw new IllegalArgumentException("Unable to find valid dateformatter");
            }
            Date date2 = dateFormat.parse(date);
            if (date2 != null) {
                return date2;
            }
            throw new ParseException("DateFormat.parse returned null", 0);
        } catch (ParseException e2) {
            throw new IllegalArgumentException("Failed to parse timestamp", e2);
        }
    }

    @JvmStatic
    public static final String toIso8601(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        INSTANCE.getClass();
        DateFormat dateFormat = iso8601Holder.get();
        if (dateFormat == null) {
            throw new IllegalArgumentException("Unable to find valid dateformatter");
        }
        String str = dateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "iso8601Format.format(date)");
        return str;
    }
}
