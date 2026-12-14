package com.amazon.rabbit.android.business.gating;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.business.resiliency.ResiliencyMetricsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResiliencyMetricsHelperImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/ResiliencyMetricsHelperImpl;", "Lcom/amazon/rabbit/android/business/resiliency/ResiliencyMetricsHelper;", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordInvalidDataError", "", "errorType", "Lcom/amazon/rabbit/android/business/gating/ResiliencyErrorType;", MetricsConstants.DESCRIPTION, "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ResiliencyMetricsHelperImpl implements ResiliencyMetricsHelper {
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public ResiliencyMetricsHelperImpl(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    @Override // com.amazon.rabbit.android.business.resiliency.ResiliencyMetricsHelper
    public void recordInvalidDataError(ResiliencyErrorType errorType, String description) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(description, "description");
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_HAS_INVALID_DATA).addAttribute(EventAttributes.ERROR_TYPE, errorType.getAttributeValue()).addAttribute(EventAttributes.DESCRIPTION, description).addFailureMetric());
    }
}
