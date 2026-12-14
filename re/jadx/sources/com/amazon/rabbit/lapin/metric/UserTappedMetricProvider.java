package com.amazon.rabbit.lapin.metric;

import com.amazon.rabbit.lapin.metric.PageMetricProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LapinMetricBric.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lapin/metric/UserTappedMetricProvider;", "PMP", "Lcom/amazon/rabbit/lapin/metric/PageMetricProvider;", "", "createTappedMetric", "Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "router", "(Lcom/amazon/rabbit/lapin/metric/PageMetricProvider;)Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UserTappedMetricProvider<PMP extends PageMetricProvider> {

    /* JADX INFO: compiled from: LapinMetricBric.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <PMP extends PageMetricProvider> LapinMetric createTappedMetric(UserTappedMetricProvider<PMP> userTappedMetricProvider, PMP router) {
            Intrinsics.checkNotNullParameter(router, "router");
            return UserTappedMetricProvider.super.createTappedMetric(router);
        }
    }

    default LapinMetric createTappedMetric(PMP router) {
        Intrinsics.checkNotNullParameter(router, "router");
        return null;
    }
}
