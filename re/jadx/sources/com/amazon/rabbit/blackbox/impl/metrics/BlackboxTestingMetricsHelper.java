package com.amazon.rabbit.blackbox.impl.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlackboxTestingMetricsHelper.kt */
/* JADX INFO: loaded from: classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/blackbox/impl/metrics/BlackboxTestingMetricsHelper;", "", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "recordBlackboxEnabled", "", "recordBlackboxDisabled", "recordBlackboxDisabledOnSyncRetry", "recordBlackboxDisabledOnLogout", "recordMessageReceived", "recordItinerarySaveResult", "success", "", "recordItineraryLoadResult", "errorType", "", "recordProcessingError", "Companion", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BlackboxTestingMetricsHelper {
    public static final String ACTION_DISABLE = "disable";
    public static final String ACTION_DISABLE_ON_LOGOUT = "disable_on_logout";
    public static final String ACTION_DISABLE_ON_SYNC_RETRY = "disable_on_sync_retry";
    public static final String ACTION_ENABLE = "enable";
    public static final String ACTION_PROCESSING_ERROR = "processing_error";
    public static final String FEATURE_NAME = "BlackboxItineraryTesting";
    public static final String SYNC_LOAD_ITINERARY = "BlackboxItineraryTesting_load";
    public static final String SYNC_SAVE_ITINERARY = "BlackboxItineraryTesting_save";
    private final IRabbitEventClient eventClient;

    @Inject
    public BlackboxTestingMetricsHelper(IRabbitEventClient eventClient) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        this.eventClient = eventClient;
    }

    public static /* synthetic */ void recordItineraryLoadResult$default(BlackboxTestingMetricsHelper blackboxTestingMetricsHelper, boolean z2, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        blackboxTestingMetricsHelper.recordItineraryLoadResult(z2, str);
    }

    public final void recordBlackboxDisabled() {
        this.eventClient.record(new RabbitMetric(EventNames.USER_INTERACTEDWITH_FEATURE).addAttribute(EventAttributes.UI_FEATURE_TYPE, FEATURE_NAME).addAttribute(EventAttributes.WORKFLOW_TYPE, "disable").addSuccessMetric());
    }

    public final void recordBlackboxDisabledOnLogout() {
        this.eventClient.record(new RabbitMetric(EventNames.USER_INTERACTEDWITH_FEATURE).addAttribute(EventAttributes.UI_FEATURE_TYPE, FEATURE_NAME).addAttribute(EventAttributes.WORKFLOW_TYPE, ACTION_DISABLE_ON_LOGOUT).addSuccessMetric());
    }

    public final void recordBlackboxDisabledOnSyncRetry() {
        this.eventClient.record(new RabbitMetric(EventNames.USER_INTERACTEDWITH_FEATURE).addAttribute(EventAttributes.UI_FEATURE_TYPE, FEATURE_NAME).addAttribute(EventAttributes.WORKFLOW_TYPE, ACTION_DISABLE_ON_SYNC_RETRY).addSuccessMetric());
    }

    public final void recordBlackboxEnabled() {
        this.eventClient.record(new RabbitMetric(EventNames.USER_INTERACTEDWITH_FEATURE).addAttribute(EventAttributes.UI_FEATURE_TYPE, FEATURE_NAME).addAttribute(EventAttributes.WORKFLOW_TYPE, "enable").addSuccessMetric());
    }

    public final void recordItineraryLoadResult(boolean success, String errorType) {
        RabbitMetric rabbitMetricAddAttribute = new RabbitMetric(EventNames.APP_PERFORMED_SYNC).addAttribute(EventAttributes.SYNC_TYPE, SYNC_LOAD_ITINERARY).addAttribute(EventAttributes.ERROR_TYPE, errorType);
        if (success) {
            rabbitMetricAddAttribute.addSuccessMetric();
        } else {
            rabbitMetricAddAttribute.addFailureMetric();
        }
        this.eventClient.record(rabbitMetricAddAttribute);
    }

    public final void recordItinerarySaveResult(boolean success) {
        RabbitMetric rabbitMetricAddAttribute = new RabbitMetric(EventNames.APP_PERFORMED_SYNC).addAttribute(EventAttributes.SYNC_TYPE, SYNC_SAVE_ITINERARY);
        if (success) {
            rabbitMetricAddAttribute.addSuccessMetric();
        } else {
            rabbitMetricAddAttribute.addFailureMetric();
        }
        this.eventClient.record(rabbitMetricAddAttribute);
    }

    public final void recordMessageReceived() {
        this.eventClient.record(new RabbitMetric(EventNames.APP_RECEIVED_MESSAGE).addAttribute(EventAttributes.MESSAGE_TYPE, FEATURE_NAME).addSuccessMetric());
    }

    public final void recordProcessingError(String errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.eventClient.record(new RabbitMetric(EventNames.USER_INTERACTEDWITH_FEATURE).addAttribute(EventAttributes.UI_FEATURE_TYPE, FEATURE_NAME).addAttribute(EventAttributes.WORKFLOW_TYPE, ACTION_PROCESSING_ERROR).addAttribute(EventAttributes.ERROR_TYPE, errorType).addFailureMetric());
    }
}
