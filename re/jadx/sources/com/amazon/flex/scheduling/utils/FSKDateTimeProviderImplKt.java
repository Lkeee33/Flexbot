package com.amazon.flex.scheduling.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: FSKDateTimeProviderImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"toEndOfDay", "Lorg/joda/time/DateTime;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FSKDateTimeProviderImplKt {
    public static final DateTime toEndOfDay(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<this>");
        DateTime dateTimeMinusSeconds = dateTime.plusDays(1).minusSeconds(1);
        Intrinsics.checkNotNullExpressionValue(dateTimeMinusSeconds, "minusSeconds(...)");
        return dateTimeMinusSeconds;
    }
}
