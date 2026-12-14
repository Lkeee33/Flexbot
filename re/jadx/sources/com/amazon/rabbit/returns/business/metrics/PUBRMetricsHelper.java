package com.amazon.rabbit.returns.business.metrics;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: PUBRMetricsHelper.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH&J \u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH&J \u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH&J$\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH&J*\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH&J\u001a\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH&J,\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsHelper;", "", "addRouteAssignmentScanMetrics", "", "isScanSuccessful", "", "isRouteValid", "routeBarcode", "", "failureReason", "recordPageStartedEvent", "pageName", "sessionId", "recordPageFinishedEvent", "operationType", "recordTappedUIEvent", "uiName", "workflowType", "recordAppLoadedEvent", MetricsConstants.DESCRIPTION, "recordDialogEvent", "dialogType", "recordNetworkCallEvent", "network_call_path", "success", "network_call_exception", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PUBRMetricsHelper {
    void addRouteAssignmentScanMetrics(boolean isScanSuccessful, boolean isRouteValid, String routeBarcode, String failureReason);

    void recordAppLoadedEvent(String workflowType, String pageName, String description, String operationType);

    void recordDialogEvent(String dialogType, String operationType);

    void recordNetworkCallEvent(String network_call_path, boolean success, String network_call_exception, String operationType);

    void recordPageFinishedEvent(String pageName, String sessionId);

    void recordPageFinishedEvent(String pageName, String operationType, String sessionId);

    void recordPageStartedEvent(String pageName, String sessionId);

    void recordPageStartedEvent(String pageName, String operationType, String sessionId);

    void recordTappedUIEvent(String uiName, String workflowType, String operationType);
}
