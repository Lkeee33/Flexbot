package com.amazon.rabbit.localrushretail.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalRushRetailMetricsHelper.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0019B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\u001c\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u000bH\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/localrushretail/metrics/LocalRushRetailMetricsHelper;", "", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "recordNowOrLaterMetric", "", "nowOrLaterResult", "", "numberOfPackages", "", "addressId", "recordGPSNotWorkingMetric", "recordWorkflowCompleteMetric", "isSuccess", "", "errorType", "recordSwipeToFinishScanMetric", "isManualEntry", "scannedPackageCount", "addCommonAttributesAndRecord", "metric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "recordNotificationShown", "LocalRushRetailMetricAttributes", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LocalRushRetailMetricsHelper {
    private final IRabbitEventClient eventClient;

    /* JADX INFO: compiled from: LocalRushRetailMetricsHelper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/localrushretail/metrics/LocalRushRetailMetricsHelper$LocalRushRetailMetricAttributes;", "", "<init>", "()V", LocalRushRetailMetricAttributes.RETURN_TO_STORE_WORKFLOW, "", "STOP_TYPE", "PICKUP_TYPE_LOCAL_RUSH_RETAIL", "NOW_OR_LATER_UI_ELEMENT", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LocalRushRetailMetricAttributes {
        public static final LocalRushRetailMetricAttributes INSTANCE = new LocalRushRetailMetricAttributes();
        public static final String NOW_OR_LATER_UI_ELEMENT = "NowOrLater";
        public static final String PICKUP_TYPE_LOCAL_RUSH_RETAIL = "LocalRushRetail";
        public static final String RETURN_TO_STORE_WORKFLOW = "RETURN_TO_STORE_WORKFLOW";
        public static final String STOP_TYPE = "ReturnToStoreStop";

        private LocalRushRetailMetricAttributes() {
        }
    }

    @Inject
    public LocalRushRetailMetricsHelper(IRabbitEventClient eventClient) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        this.eventClient = eventClient;
    }

    private final void addCommonAttributesAndRecord(RabbitMetric metric) {
        metric.addAttribute(EventAttributes.WORKFLOW_TYPE, LocalRushRetailMetricAttributes.RETURN_TO_STORE_WORKFLOW).addAttribute(EventAttributes.STOP_TYPE, LocalRushRetailMetricAttributes.STOP_TYPE).addAttribute(EventAttributes.PICKUP_PROGRAM_TYPE, LocalRushRetailMetricAttributes.PICKUP_TYPE_LOCAL_RUSH_RETAIL);
        this.eventClient.record(metric);
    }

    public static /* synthetic */ void recordWorkflowCompleteMetric$default(LocalRushRetailMetricsHelper localRushRetailMetricsHelper, boolean z2, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordWorkflowCompleteMetric");
        }
        if ((i2 & 2) != 0) {
            str = "";
        }
        localRushRetailMetricsHelper.recordWorkflowCompleteMetric(z2, str);
    }

    public void recordGPSNotWorkingMetric() {
        addCommonAttributesAndRecord(new RabbitMetric(EventNames.USER_SELECTED_GPSNOTWORKING));
    }

    public void recordNotificationShown() {
        RabbitMetric rabbitMetricAddAttribute = new RabbitMetric(EventNames.APP_RECEIVED_LOCALNOTIFICATION).addAttribute(EventAttributes.PICKUP_PROGRAM_TYPE, LocalRushRetailMetricAttributes.PICKUP_TYPE_LOCAL_RUSH_RETAIL);
        Intrinsics.checkNotNullExpressionValue(rabbitMetricAddAttribute, "addAttribute(...)");
        this.eventClient.record(rabbitMetricAddAttribute);
    }

    public void recordNowOrLaterMetric(String nowOrLaterResult, int numberOfPackages, String addressId) {
        Intrinsics.checkNotNullParameter(nowOrLaterResult, "nowOrLaterResult");
        RabbitMetric rabbitMetricAddAttribute = new RabbitMetric(EventNames.USER_INTERACTEDWITH_FEATURE).addAttribute(EventAttributes.UI_ELEMENT, LocalRushRetailMetricAttributes.NOW_OR_LATER_UI_ELEMENT).addAttribute(EventAttributes.DESCRIPTION, nowOrLaterResult);
        EventAttributes eventAttributes = EventAttributes.ADDRESS_ID;
        if (addressId == null) {
            addressId = "unknown";
        }
        RabbitMetric rabbitMetricAddMetric = rabbitMetricAddAttribute.addAttribute(eventAttributes, addressId).addMetric(EventMetrics.ITEM_COUNT, (Number) Integer.valueOf(numberOfPackages));
        Intrinsics.checkNotNull(rabbitMetricAddMetric);
        addCommonAttributesAndRecord(rabbitMetricAddMetric);
    }

    public void recordSwipeToFinishScanMetric(boolean isManualEntry, int scannedPackageCount) {
        RabbitMetric rabbitMetricAddMetric = new RabbitMetric(EventNames.USER_SCANNED_PACKAGE).addAttribute(EventAttributes.SCAN_METHOD, isManualEntry ? "Manual" : "Camera").addMetric(EventMetrics.ITEM_COUNT, (Number) Integer.valueOf(scannedPackageCount));
        Intrinsics.checkNotNull(rabbitMetricAddMetric);
        addCommonAttributesAndRecord(rabbitMetricAddMetric);
    }

    public void recordWorkflowCompleteMetric(boolean isSuccess, String errorType) {
        IRabbitEventClient iRabbitEventClient = this.eventClient;
        RabbitMetric rabbitMetricAddAttribute = new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW).addAttribute(EventAttributes.WORKFLOW_TYPE, LocalRushRetailMetricAttributes.RETURN_TO_STORE_WORKFLOW).addAttribute(EventAttributes.STOP_TYPE, LocalRushRetailMetricAttributes.STOP_TYPE).addAttribute(EventAttributes.PICKUP_PROGRAM_TYPE, LocalRushRetailMetricAttributes.PICKUP_TYPE_LOCAL_RUSH_RETAIL);
        EventAttributes eventAttributes = EventAttributes.ERROR_TYPE;
        if (errorType == null) {
            errorType = "";
        }
        iRabbitEventClient.record(rabbitMetricAddAttribute.addAttribute(eventAttributes, errorType).addSuccessMetric(isSuccess));
    }
}
