package com.amazon.rabbit.lmp.earnings.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitMetricsFactory.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"safeStartTimer", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "eventMetrics", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "safeStopTimer", "safeAddCause", "cause", "", "LMPEarningsViewAndroidLibrary_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RabbitMetricsFactoryKt {
    public static final RabbitMetric safeAddCause(RabbitMetric rabbitMetric, Throwable th) {
        Intrinsics.checkNotNullParameter(rabbitMetric, "<this>");
        if (th != null) {
            rabbitMetric.addAttribute(EventAttributes.CAUGHT_EXCEPTION_CLASS, th.getClass().getSimpleName());
            String message = th.getMessage();
            if (message != null) {
                rabbitMetric.addAttribute(EventAttributes.CAUGHT_EXCEPTION_MESSAGE, message);
            }
        }
        return rabbitMetric;
    }

    public static final RabbitMetric safeStartTimer(RabbitMetric rabbitMetric, EventMetrics eventMetrics) {
        Intrinsics.checkNotNullParameter(rabbitMetric, "<this>");
        Intrinsics.checkNotNullParameter(eventMetrics, "eventMetrics");
        if (rabbitMetric.isTimerRunning(eventMetrics)) {
            return rabbitMetric;
        }
        RabbitMetric rabbitMetricStartTimer = rabbitMetric.startTimer(eventMetrics);
        Intrinsics.checkNotNull(rabbitMetricStartTimer);
        return rabbitMetricStartTimer;
    }

    public static final RabbitMetric safeStopTimer(RabbitMetric rabbitMetric, EventMetrics eventMetrics) {
        Intrinsics.checkNotNullParameter(rabbitMetric, "<this>");
        Intrinsics.checkNotNullParameter(eventMetrics, "eventMetrics");
        if (!rabbitMetric.isTimerRunning(eventMetrics)) {
            return rabbitMetric;
        }
        RabbitMetric rabbitMetricStopTimer = rabbitMetric.stopTimer(eventMetrics);
        Intrinsics.checkNotNull(rabbitMetricStopTimer);
        return rabbitMetricStopTimer;
    }
}
