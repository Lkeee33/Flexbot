package com.amazon.rabbit.unifiedpickups.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomerReturnOrchestratorMetricsHelper.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\nJ\u001e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/metrics/CustomerReturnOrchestratorMetricsHelper;", "", "metricsClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "recordedInstructionsPageVariants", "", "Lcom/amazon/rabbit/unifiedpickups/metrics/InstructionsPageVariant;", "recordUnattendedFunnelStarted", "", "recordUnattendedFunnelCompleted", "success", "", "recordCaptureStarted", "recordCaptureCompleted", "recordCaptureFailed", "recordInstructionsPageShown", "isUnattendedPickup", "shouldUseProductBarcodeScan", "recordStopLevelException", "reasonCode", "", "pickupType", "packageCount", "", "Companion", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomerReturnOrchestratorMetricsHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final IRabbitEventClient metricsClient;
    private final Set<InstructionsPageVariant> recordedInstructionsPageVariants;

    /* JADX INFO: compiled from: CustomerReturnOrchestratorMetricsHelper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/metrics/CustomerReturnOrchestratorMetricsHelper$Companion;", "", "<init>", "()V", "pickupTypeFor", "", "shouldUseUnattendedPickup", "", "shouldTakePhotoOnPickup", "pickupTypeFor$RabbitUnifiedPickups_Kotlin_release", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String pickupTypeFor$RabbitUnifiedPickups_Kotlin_release(boolean shouldUseUnattendedPickup, boolean shouldTakePhotoOnPickup) {
            if (shouldUseUnattendedPickup) {
                return PickupMetricNames.PICKUP_TYPE_UNATTENDED;
            }
            return shouldTakePhotoOnPickup ? PickupMetricNames.PICKUP_TYPE_PHOTO_ON_PICKUP : PickupMetricNames.PICKUP_TYPE_ATTENDED;
        }
    }

    @Inject
    public CustomerReturnOrchestratorMetricsHelper(IRabbitEventClient metricsClient) {
        Intrinsics.checkNotNullParameter(metricsClient, "metricsClient");
        this.metricsClient = metricsClient;
        this.recordedInstructionsPageVariants = new LinkedHashSet();
    }

    public final void recordCaptureCompleted(boolean success) {
        IRabbitEventClient iRabbitEventClient = this.metricsClient;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, PickupMetricNames.PHOTO_CAPTURE_WORKFLOW_TYPE);
        rabbitMetric.addMetric(EventMetrics.SUCCESS, success);
        iRabbitEventClient.record(rabbitMetric);
    }

    public final void recordCaptureFailed() {
        IRabbitEventClient iRabbitEventClient = this.metricsClient;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_GENERAL_WORKFLOW_ERROR);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, PickupMetricNames.PHOTO_CAPTURE_WORKFLOW_TYPE);
        rabbitMetric.addAttribute(EventAttributes.ERROR_TYPE, PickupMetricNames.CAPTURE_FAILED_ERROR);
        iRabbitEventClient.record(rabbitMetric);
    }

    public final void recordCaptureStarted() {
        IRabbitEventClient iRabbitEventClient = this.metricsClient;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_STARTED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, PickupMetricNames.PHOTO_CAPTURE_WORKFLOW_TYPE);
        rabbitMetric.addMetric(EventMetrics.SUCCESS, true);
        iRabbitEventClient.record(rabbitMetric);
    }

    public final void recordInstructionsPageShown(boolean isUnattendedPickup, boolean shouldUseProductBarcodeScan, boolean success) {
        List<InstructionsPageVariant> listActiveVariants$RabbitUnifiedPickups_Kotlin_release = InstructionsPageVariant.INSTANCE.activeVariants$RabbitUnifiedPickups_Kotlin_release(isUnattendedPickup, shouldUseProductBarcodeScan);
        ArrayList<InstructionsPageVariant> arrayList = new ArrayList();
        for (Object obj : listActiveVariants$RabbitUnifiedPickups_Kotlin_release) {
            if (this.recordedInstructionsPageVariants.add((InstructionsPageVariant) obj)) {
                arrayList.add(obj);
            }
        }
        for (InstructionsPageVariant instructionsPageVariant : arrayList) {
            IRabbitEventClient iRabbitEventClient = this.metricsClient;
            RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_LOADED_PAGE);
            rabbitMetric.addAttribute(EventAttributes.PAGE_LOADED, instructionsPageVariant.getPage());
            rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, instructionsPageVariant.getWorkflowType());
            rabbitMetric.addMetric(EventMetrics.SUCCESS, success);
            iRabbitEventClient.record(rabbitMetric);
        }
    }

    public final void recordStopLevelException(String reasonCode, String pickupType, int packageCount) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        Intrinsics.checkNotNullParameter(pickupType, "pickupType");
        IRabbitEventClient iRabbitEventClient = this.metricsClient;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_MARKED_UNPICKUPABLE);
        rabbitMetric.addAttribute(EventAttributes.PICKUP_TYPE, pickupType);
        rabbitMetric.addAttribute(EventAttributes.REASON_CODE, reasonCode);
        rabbitMetric.addMetric(EventMetrics.SUCCESS, true);
        rabbitMetric.addMetric(EventMetrics.PACKAGE_COUNT, (Number) Long.valueOf(packageCount));
        iRabbitEventClient.record(rabbitMetric);
    }

    public final void recordUnattendedFunnelCompleted(boolean success) {
        IRabbitEventClient iRabbitEventClient = this.metricsClient;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, PickupMetricNames.UNATTENDED_PICKUP_WORKFLOW_TYPE);
        rabbitMetric.addMetric(EventMetrics.SUCCESS, success);
        iRabbitEventClient.record(rabbitMetric);
    }

    public final void recordUnattendedFunnelStarted() {
        IRabbitEventClient iRabbitEventClient = this.metricsClient;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_STARTED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, PickupMetricNames.UNATTENDED_PICKUP_WORKFLOW_TYPE);
        rabbitMetric.addMetric(EventMetrics.SUCCESS, true);
        iRabbitEventClient.record(rabbitMetric);
    }
}
