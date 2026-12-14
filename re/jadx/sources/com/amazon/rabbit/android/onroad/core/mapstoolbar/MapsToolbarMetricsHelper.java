package com.amazon.rabbit.android.onroad.core.mapstoolbar;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsToolbarMetricsHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarMetricsHelper;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordClickMetrics", "", "uiFeatureType", "", "recordToolbarLaunched", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsToolbarMetricsHelper {
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    public MapsToolbarMetricsHelper(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public final void recordClickMetrics(String uiFeatureType) {
        Intrinsics.checkNotNullParameter(uiFeatureType, "uiFeatureType");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addSuccessMetric();
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, uiFeatureType);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordToolbarLaunched() {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_LOADED_PAGE);
        rabbitMetric.addSuccessMetric();
        rabbitMetric.addAttribute(EventAttributes.PAGE_LOADED, "DeliverScreen");
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }
}
