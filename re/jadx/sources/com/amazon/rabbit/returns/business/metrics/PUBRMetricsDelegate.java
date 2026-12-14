package com.amazon.rabbit.returns.business.metrics;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PUBRMetricsDelegate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0016J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0016J \u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0016J \u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0016J(\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0002J \u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0002J$\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016J*\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016J,\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsDelegate;", "Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsHelper;", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "getMobileAnalyticsHelper", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "WORKFLOW_TYPE", "", "getWORKFLOW_TYPE", "()Ljava/lang/String;", "routeScanMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "addRouteAssignmentScanMetrics", "", "isScanSuccessful", "", "isRouteValid", "routeBarcode", "failureReason", "recordPageStartedEvent", "pageName", "sessionId", "recordPageFinishedEvent", "operationType", "recordPageEvent", MetricsConstants.DESCRIPTION, ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "recordTappedUIEvent", "uiName", "workflowType", "recordAppLoadedEvent", "recordDialogEvent", "dialogType", "recordNetworkCallEvent", "network_call_path", "success", "network_call_exception", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PUBRMetricsDelegate implements PUBRMetricsHelper {
    private final String WORKFLOW_TYPE;
    private final MobileAnalyticsHelper mobileAnalyticsHelper;
    private final RabbitMetric routeScanMetric;

    @Inject
    public PUBRMetricsDelegate(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
        this.WORKFLOW_TYPE = "PUBR";
        this.routeScanMetric = new RabbitMetric(EventNames.USER_SCANNED_ROUTE_QRCODE);
    }

    private final void recordPageEvent(String pageName, String description, String sessionId) {
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_LOADED_PAGE);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, description);
        rabbitMetric.addAttribute(EventAttributes.PAGE_LOADED, pageName);
        rabbitMetric.addAttribute(EventAttributes.SESSION_ID, sessionId);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, this.WORKFLOW_TYPE);
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    private final void recordPageEvent(String pageName, String description, String sessionId, String returnsVersion) {
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_LOADED_PAGE);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, description);
        rabbitMetric.addAttribute(EventAttributes.PAGE_LOADED, pageName);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, this.WORKFLOW_TYPE);
        rabbitMetric.addAttribute(EventAttributes.SESSION_ID, sessionId);
        rabbitMetric.addAttribute(EventAttributes.OPERATION_TYPE, returnsVersion);
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    @Override // com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper
    public void addRouteAssignmentScanMetrics(boolean isScanSuccessful, boolean isRouteValid, String routeBarcode, String failureReason) {
        Intrinsics.checkNotNullParameter(routeBarcode, "routeBarcode");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = this.routeScanMetric;
        rabbitMetric.stopTimer(EventMetrics.DURATION);
        rabbitMetric.addAttribute(EventAttributes.QR_CODE, routeBarcode);
        rabbitMetric.addMetric(EventMetrics.IS_QRCODE_VALID, isRouteValid);
        if (isScanSuccessful) {
            rabbitMetric.addSuccessMetric();
        } else {
            EventAttributes eventAttributes = EventAttributes.ERROR_TYPE;
            if (failureReason == null) {
                failureReason = "Unknown failure reason";
            }
            rabbitMetric.addAttribute(eventAttributes, failureReason);
            rabbitMetric.addFailureMetric();
        }
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final MobileAnalyticsHelper getMobileAnalyticsHelper() {
        return this.mobileAnalyticsHelper;
    }

    public final String getWORKFLOW_TYPE() {
        return this.WORKFLOW_TYPE;
    }

    @Override // com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper
    public void recordAppLoadedEvent(String workflowType, String pageName, String description, String operationType) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(description, "description");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_LOADED_PAGE);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, workflowType);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, description);
        rabbitMetric.addAttribute(EventAttributes.PAGE_LOADED, pageName);
        if (operationType != null) {
            rabbitMetric.addAttribute(EventAttributes.OPERATION_TYPE, operationType);
        }
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    @Override // com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper
    public void recordDialogEvent(String dialogType, String operationType) {
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_DISPLAYED_DIALOG);
        rabbitMetric.addAttribute(EventAttributes.DIALOG_TYPE, dialogType);
        if (operationType != null) {
            rabbitMetric.addAttribute(EventAttributes.OPERATION_TYPE, operationType);
        }
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    @Override // com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper
    public void recordNetworkCallEvent(String network_call_path, boolean success, String network_call_exception, String operationType) {
        Intrinsics.checkNotNullParameter(network_call_path, "network_call_path");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_MADE_NETWORKCALL);
        rabbitMetric.addAttribute(EventAttributes.NETWORK_CALL_PATH, network_call_path);
        rabbitMetric.addMetric(EventMetrics.SUCCESS, success);
        if (network_call_exception != null) {
            rabbitMetric.addAttribute(EventAttributes.NETWORK_CALL_EXCEPTION, network_call_exception);
        }
        if (operationType != null) {
            rabbitMetric.addAttribute(EventAttributes.OPERATION_TYPE, operationType);
        }
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    @Override // com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper
    public void recordPageFinishedEvent(String pageName, String sessionId) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        recordPageEvent(pageName, PickupPreReqMetricsDelegateImpl.FINISH, sessionId);
    }

    @Override // com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper
    public void recordPageFinishedEvent(String pageName, String sessionId, String operationType) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        recordPageEvent(pageName, PickupPreReqMetricsDelegateImpl.FINISH, operationType, sessionId);
    }

    @Override // com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper
    public void recordPageStartedEvent(String pageName, String sessionId) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        recordPageEvent(pageName, PickupPreReqMetricsDelegateImpl.START, sessionId);
    }

    @Override // com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper
    public void recordPageStartedEvent(String pageName, String sessionId, String operationType) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        recordPageEvent(pageName, PickupPreReqMetricsDelegateImpl.START, operationType, sessionId);
    }

    @Override // com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper
    public void recordTappedUIEvent(String uiName, String workflowType, String operationType) {
        Intrinsics.checkNotNullParameter(uiName, "uiName");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, uiName);
        if (workflowType != null) {
            rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, workflowType);
        }
        if (operationType != null) {
            rabbitMetric.addAttribute(EventAttributes.OPERATION_TYPE, operationType);
        }
        mobileAnalyticsHelper.record(rabbitMetric);
    }
}
