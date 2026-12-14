package com.amazon.rabbit.smartpackage.qr.metrics;

import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.presentation.wayfinding.overview.WayfindingOverviewFirstTimeHelper;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartPackageMetricsReporter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J0\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH&J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H&J(\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H&J(\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH&J \u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/smartpackage/qr/metrics/SmartPackageMetricsReporter;", "", "recordFlowTriggered", "", "context", "Lcom/amazon/rabbit/smartpackage/qr/metrics/SmartPackageMetricsContext;", "recordFlowSkippedForDeliveryType", "deliveryType", "", "recordQrGenerationSucceeded", "qrCodeCount", "", "residentCount", "packageCount", "payloadBytes", "recordQrGenerationFailed", "failureReason", "Lcom/amazon/rabbit/smartpackage/qr/metrics/SmartPackageQrFailureReason;", "recordScreenDisplayed", "page", "Lcom/amazon/rabbit/smartpackage/qr/metrics/SmartPackagePageLoaded;", "recordUiElementTapped", "uiElement", "Lcom/amazon/rabbit/smartpackage/qr/metrics/SmartPackageUiElement;", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "durationMillis", "", "recordCarouselNavigation", "recordFlowCompleted", WayfindingOverviewFirstTimeHelper.STOP_ARRIVAL_GUIDANCE_KEY_SUBSTOP_COUNT, "recordFlowSkipped", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SmartPackageMetricsReporter {
    void recordCarouselNavigation(SmartPackageMetricsContext context, SmartPackageUiElement uiElement);

    void recordFlowCompleted(SmartPackageMetricsContext context, int substopCount, int qrCodeCount, long durationMillis);

    void recordFlowSkipped(SmartPackageMetricsContext context, SmartPackagePageLoaded ingressPoint, long durationMillis);

    void recordFlowSkippedForDeliveryType(SmartPackageMetricsContext context, String deliveryType);

    void recordFlowTriggered(SmartPackageMetricsContext context);

    void recordQrGenerationFailed(SmartPackageMetricsContext context, SmartPackageQrFailureReason failureReason);

    void recordQrGenerationSucceeded(SmartPackageMetricsContext context, int qrCodeCount, int residentCount, int packageCount, int payloadBytes);

    void recordScreenDisplayed(SmartPackageMetricsContext context, SmartPackagePageLoaded page);

    void recordUiElementTapped(SmartPackageMetricsContext context, SmartPackageUiElement uiElement, SmartPackagePageLoaded ingressPoint, long durationMillis);
}
