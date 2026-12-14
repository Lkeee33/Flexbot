package com.amazon.rabbit.unifiedpickups.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProductImageMetricsHelper.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/metrics/ProductImageMetricsHelper;", "", "metricsClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "recordProductImageLoaded", "", "rendered", "", "stopId", "", "fulfillmentId", "scannableId", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProductImageMetricsHelper {
    private final IRabbitEventClient metricsClient;

    @Inject
    public ProductImageMetricsHelper(IRabbitEventClient metricsClient) {
        Intrinsics.checkNotNullParameter(metricsClient, "metricsClient");
        this.metricsClient = metricsClient;
    }

    public final void recordProductImageLoaded(boolean rendered, String stopId, String fulfillmentId, String scannableId) {
        IRabbitEventClient iRabbitEventClient = this.metricsClient;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_PROCESSED_IMAGE);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, PickupMetricNames.PRODUCT_DETAILS_IMAGES_WORKFLOW_TYPE);
        EventAttributes eventAttributes = EventAttributes.STOP_ID;
        if (stopId == null) {
            stopId = "";
        }
        rabbitMetric.addAttribute(eventAttributes, stopId);
        EventAttributes eventAttributes2 = EventAttributes.FULFILLMENT_ID;
        if (fulfillmentId == null) {
            fulfillmentId = "";
        }
        rabbitMetric.addAttribute(eventAttributes2, fulfillmentId);
        EventAttributes eventAttributes3 = EventAttributes.SCANNABLE_ID;
        if (scannableId == null) {
            scannableId = "";
        }
        rabbitMetric.addAttribute(eventAttributes3, scannableId);
        rabbitMetric.addMetric(EventMetrics.SUCCESS, rendered);
        iRabbitEventClient.record(rabbitMetric);
    }
}
