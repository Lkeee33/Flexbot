package com.amazon.rabbit.lapin.metric;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LapinMetric.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0015\u0010\b\u001a\u00020\u0001*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0015\u0010\f\u001a\u00020\u0001*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\"\u0015\u0010\u000e\u001a\u00020\u0001*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"TRUE", "", "FALSE", "recordUsing", "", "Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "metricsService", "Lcom/amazon/rabbit/lapin/metric/MetricsService;", "metricValue", "", "getMetricValue", "(Z)Ljava/lang/String;", "toExpandToActionMetric", "getToExpandToActionMetric", "toCheckBoxStateMetric", "getToCheckBoxStateMetric", "LapinCommon-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LapinMetricKt {
    private static final String FALSE = "FALSE";
    private static final String TRUE = "TRUE";

    public static final String getMetricValue(boolean z2) {
        return z2 ? "TRUE" : "FALSE";
    }

    public static final String getToCheckBoxStateMetric(boolean z2) {
        return z2 ? "CHECKED" : "UNCHECKED";
    }

    public static final String getToExpandToActionMetric(boolean z2) {
        return z2 ? "EXPAND" : "SHRINK";
    }

    public static final void recordUsing(LapinMetric lapinMetric, MetricsService metricsService) {
        Intrinsics.checkNotNullParameter(lapinMetric, "<this>");
        Intrinsics.checkNotNullParameter(metricsService, "metricsService");
        metricsService.record(lapinMetric);
    }
}
