package com.amazon.flex.scheduling.utils;

import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NumberUtils.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"formatWithPrecision", "", "", "maxPrecision", "Lcom/amazon/flex/scheduling/utils/Precision;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NumberUtilsKt {
    public static final String formatWithPrecision(double d2, Precision maxPrecision) {
        Intrinsics.checkNotNullParameter(maxPrecision, "maxPrecision");
        String str = new DecimalFormat(maxPrecision.getFormat()).format(d2);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String formatWithPrecision$default(double d2, Precision precision, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            precision = Precision.ONE;
        }
        return formatWithPrecision(d2, precision);
    }
}
