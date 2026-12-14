package com.amazon.flex.scheduling.offers.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: SchedulingOfferDateTimeFormatter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\bH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/utils/DateTimeFormatter;", "", "isDeviceTimeIn24Hrs", "", "formatMillis", "", "format", "epochMillis", "", "formatSeconds", "epochSeconds", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DateTimeFormatter {
    String formatMillis(String format, long epochMillis);

    String formatSeconds(String format, long epochSeconds);

    boolean isDeviceTimeIn24Hrs();
}
