package com.amazon.rabbit.pickup.util;

import android.content.Context;
import com.amazon.rabbit.android.shared.resources.StringsProvider;
import com.amazon.rabbit.pickup.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinuteToHourFormatter.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H$J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H$R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/pickup/util/MinuteToHourFormatter;", "", "<init>", "()V", "hourTextId", "", "getHourTextId", "()I", "minuteTextId", "format", "", "context", "Landroid/content/Context;", "forMinutes", "", "stringsProvider", "Lcom/amazon/rabbit/android/shared/resources/StringsProvider;", "hours", "minutes", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MinuteToHourFormatter {
    private final int hourTextId = R.plurals.hour_full_text;
    private final int minuteTextId = R.string.minutes_full_text;

    public abstract String format(Context context, int hours, int minutes);

    public final String format(Context context, long forMinutes) {
        Intrinsics.checkNotNullParameter(context, "context");
        long j2 = 60;
        int i2 = (int) (forMinutes / j2);
        int i3 = (int) (forMinutes % j2);
        if (i2 == 0 && i3 == 0) {
            return "";
        }
        if (i2 == 0) {
            String string = context.getString(this.minuteTextId, Integer.valueOf(i3));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i3 != 0) {
            return format(context, i2, i3);
        }
        String quantityString = context.getResources().getQuantityString(this.hourTextId, i2, Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    public abstract String format(StringsProvider stringsProvider, int hours, int minutes);

    public final String format(StringsProvider stringsProvider, long forMinutes) {
        Intrinsics.checkNotNullParameter(stringsProvider, "stringsProvider");
        long j2 = 60;
        int i2 = (int) (forMinutes / j2);
        int i3 = (int) (forMinutes % j2);
        if (i2 == 0 && i3 == 0) {
            return "";
        }
        if (i2 == 0) {
            return stringsProvider.getString(this.minuteTextId, Integer.valueOf(i3));
        }
        return i3 == 0 ? stringsProvider.getQuantityString(this.hourTextId, i2, Integer.valueOf(i2)) : format(stringsProvider, i2, i3);
    }

    public final int getHourTextId() {
        return this.hourTextId;
    }
}
