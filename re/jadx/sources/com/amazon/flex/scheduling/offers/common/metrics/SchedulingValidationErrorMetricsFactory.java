package com.amazon.flex.scheduling.offers.common.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.offers.common.data.SchedulingValidationError;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingValidationErrorMetricsFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/metrics/SchedulingValidationErrorMetricsFactory;", "", "<init>", "()V", "makeSchedulingValidationErrorRabbitMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "error", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SchedulingValidationErrorMetricsFactory {
    public static final int $stable = 0;
    public static final SchedulingValidationErrorMetricsFactory INSTANCE = new SchedulingValidationErrorMetricsFactory();

    private SchedulingValidationErrorMetricsFactory() {
    }

    public final RabbitMetric makeSchedulingValidationErrorRabbitMetric(SchedulingValidationError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_HAS_INVALID_DATA);
        rabbitMetric.addMetric(EventMetrics.EVENT_COUNT, (Number) 1);
        rabbitMetric.addAttribute(EventAttributes.ERROR_TYPE, error.getLabel());
        rabbitMetric.addAttribute(EventAttributes.SDK, "FSOffers");
        rabbitMetric.addFailureMetric();
        if (error instanceof SchedulingValidationError.InvalidServiceArea) {
            rabbitMetric.addAttribute(EventAttributes.FAILURE_REASON, ((SchedulingValidationError.InvalidServiceArea) error).getServiceAreaId());
        }
        return rabbitMetric;
    }
}
