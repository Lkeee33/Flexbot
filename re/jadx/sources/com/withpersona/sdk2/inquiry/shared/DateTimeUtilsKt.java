package com.withpersona.sdk2.inquiry.shared;

import com.amazonaws.util.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateTimeUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DateTimeUtilsKt {
    public static final String toIsoString(long j2) {
        String str = new SimpleDateFormat(DateUtils.ISO8601_DATE_PATTERN, Locale.US).format(new Date(j2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
