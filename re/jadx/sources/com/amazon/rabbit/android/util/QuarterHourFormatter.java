package com.amazon.rabbit.android.util;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuarterHourFormatter.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/util/QuarterHourFormatter;", "Lcom/amazon/rabbit/android/util/MinuteToHourFormatter;", "<init>", "()V", "format", "", "context", "Landroid/content/Context;", "hours", "", "minutes", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuarterHourFormatter extends MinuteToHourFormatter {
    public static final int $stable = 0;

    @Override // com.amazon.rabbit.android.util.MinuteToHourFormatter
    public String format(Context context, int hours, int minutes) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (1 <= minutes && minutes < 16) {
            String quantityString = context.getResources().getQuantityString(getHourTextId(), hours + 1, LocusIdCompat$$ExternalSyntheticOutline0.m(hours, ".25"));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            return quantityString;
        }
        if (16 <= minutes && minutes < 31) {
            String quantityString2 = context.getResources().getQuantityString(getHourTextId(), hours + 1, LocusIdCompat$$ExternalSyntheticOutline0.m(hours, ".5"));
            Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
            return quantityString2;
        }
        if (31 <= minutes && minutes < 46) {
            String quantityString3 = context.getResources().getQuantityString(getHourTextId(), hours + 1, LocusIdCompat$$ExternalSyntheticOutline0.m(hours, ".75"));
            Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
            return quantityString3;
        }
        int i2 = hours + 1;
        String quantityString4 = context.getResources().getQuantityString(getHourTextId(), i2, String.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(quantityString4, "getQuantityString(...)");
        return quantityString4;
    }
}
