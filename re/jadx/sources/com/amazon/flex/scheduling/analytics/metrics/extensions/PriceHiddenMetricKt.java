package com.amazon.flex.scheduling.analytics.metrics.extensions;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PriceHiddenMetric.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¨\u0006\u0006"}, d2 = {"recordPriceHiddenHasInvalidDataMetric", "", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "id", "", MetricsConstants.ATTR_SDK, "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PriceHiddenMetricKt {
    public static final void recordPriceHiddenHasInvalidDataMetric(MobileAnalyticsHelper mobileAnalyticsHelper, String id, String sdk) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_HAS_INVALID_DATA);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, "HidePrice");
        rabbitMetric.addAttribute(EventAttributes.SCHEDULE_OFFER_ID, id);
        rabbitMetric.addAttribute(EventAttributes.SDK, sdk);
        mobileAnalyticsHelper.record(rabbitMetric);
    }
}
