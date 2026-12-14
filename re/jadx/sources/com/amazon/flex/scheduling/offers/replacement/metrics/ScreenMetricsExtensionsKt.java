package com.amazon.flex.scheduling.offers.replacement.metrics;

import kotlin.Metadata;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: ScreenMetricsExtensions.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, d2 = {"PERCENT", "", "toPercentOfScreenHeight", "screenHeightPx", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ScreenMetricsExtensionsKt {
    private static final int PERCENT = 100;

    public static final int toPercentOfScreenHeight(int i2, int i3) {
        if (i3 <= 0) {
            return 0;
        }
        return RangesKt___RangesKt.coerceIn((i2 * 100) / i3, 0, 100);
    }
}
