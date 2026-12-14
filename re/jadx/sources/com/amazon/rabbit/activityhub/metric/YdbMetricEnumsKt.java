package com.amazon.rabbit.activityhub.metric;

import kotlin.Metadata;

/* JADX INFO: compiled from: YdbMetricEnums.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, d2 = {"isIncreaseToMetric", "", "", "(Z)Ljava/lang/String;", "isPositiveToMetric", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class YdbMetricEnumsKt {
    public static final String isIncreaseToMetric(boolean z2) {
        return z2 ? "INCREASE" : "DECREASE";
    }

    public static final String isPositiveToMetric(boolean z2) {
        return z2 ? "POSITIVE" : "NEGATIVE";
    }
}
