package com.amazon.flex.scheduling.offers.utils;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingOfferDateTimeFormatter.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Deprecated
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/utils/SchedulingOfferDateTimeFormatter;", "Lcom/amazon/flex/scheduling/offers/utils/DateTimeFormatter;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "isDeviceTimeIn24Hrs", "", "formatMillis", "", "format", "epochMillis", "", "formatSeconds", "epochSeconds", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SchedulingOfferDateTimeFormatter implements DateTimeFormatter {
    public static final int $stable = 8;
    private final Context context;

    public SchedulingOfferDateTimeFormatter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.amazon.flex.scheduling.offers.utils.DateTimeFormatter
    public String formatMillis(String format, long epochMillis) {
        Intrinsics.checkNotNullParameter(format, "format");
        return DateFormat.format(format, epochMillis).toString();
    }

    @Override // com.amazon.flex.scheduling.offers.utils.DateTimeFormatter
    public String formatSeconds(String format, long epochSeconds) {
        Intrinsics.checkNotNullParameter(format, "format");
        return formatMillis(format, epochSeconds * 1000);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.amazon.flex.scheduling.offers.utils.DateTimeFormatter
    public boolean isDeviceTimeIn24Hrs() {
        return DateFormat.is24HourFormat(this.context);
    }
}
