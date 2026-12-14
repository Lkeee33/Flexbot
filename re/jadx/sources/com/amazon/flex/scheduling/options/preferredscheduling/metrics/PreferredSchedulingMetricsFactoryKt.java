package com.amazon.flex.scheduling.options.preferredscheduling.metrics;

import com.amazon.flex.scheduling.analytics.metrics.UIFeatureType;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreferredSchedulingMetricsFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0005"}, d2 = {"uiFeatureType", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "feature", "Lcom/amazon/flex/scheduling/analytics/metrics/UIFeatureType;", "dialogType", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PreferredSchedulingMetricsFactoryKt {
    public static final RabbitMetric dialogType(RabbitMetric rabbitMetric, UIFeatureType feature) {
        Intrinsics.checkNotNullParameter(rabbitMetric, "<this>");
        Intrinsics.checkNotNullParameter(feature, "feature");
        RabbitMetric rabbitMetricAddAttribute = rabbitMetric.addAttribute(EventAttributes.DIALOG_TYPE, feature.getValue());
        Intrinsics.checkNotNullExpressionValue(rabbitMetricAddAttribute, "addAttribute(...)");
        return rabbitMetricAddAttribute;
    }

    public static final RabbitMetric uiFeatureType(RabbitMetric rabbitMetric, UIFeatureType feature) {
        Intrinsics.checkNotNullParameter(rabbitMetric, "<this>");
        Intrinsics.checkNotNullParameter(feature, "feature");
        RabbitMetric rabbitMetricAddAttribute = rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, feature.getValue());
        Intrinsics.checkNotNullExpressionValue(rabbitMetricAddAttribute, "addAttribute(...)");
        return rabbitMetricAddAttribute;
    }
}
