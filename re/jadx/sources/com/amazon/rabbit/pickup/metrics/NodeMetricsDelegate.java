package com.amazon.rabbit.pickup.metrics;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NodeMetricsDelegate.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\tH\u0016J\u0012\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/pickup/metrics/NodeMetricsDelegate;", "Lcom/amazon/rabbit/pickup/metrics/NodeMetricsHelping;", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "getMobileAnalyticsHelper", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "WORKFLOW_TYPE", "", "getWORKFLOW_TYPE", "()Ljava/lang/String;", "recordPageStartedEvent", "", "pageName", "recordPageFinishedEvent", "recordPageEvent", MetricsConstants.DESCRIPTION, "recordTappedUIEvent", "uiName", "recordWorkflowStartMetric", "tsmsSessionId", "recordWorkflowEndMetric", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NodeMetricsDelegate implements NodeMetricsHelping {
    private final String WORKFLOW_TYPE;
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public NodeMetricsDelegate(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
        this.WORKFLOW_TYPE = "START_OF_WORK_INFO";
    }

    private final void recordPageEvent(String pageName, String description) {
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_LOADED_PAGE);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, description);
        rabbitMetric.addAttribute(EventAttributes.PAGE_LOADED, pageName);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, this.WORKFLOW_TYPE);
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final MobileAnalyticsHelper getMobileAnalyticsHelper() {
        return this.mobileAnalyticsHelper;
    }

    public final String getWORKFLOW_TYPE() {
        return this.WORKFLOW_TYPE;
    }

    @Override // com.amazon.rabbit.pickup.metrics.NodeMetricsHelping
    public void recordPageFinishedEvent(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        recordPageEvent(pageName, PickupPreReqMetricsDelegateImpl.FINISH);
    }

    @Override // com.amazon.rabbit.pickup.metrics.NodeMetricsHelping
    public void recordPageStartedEvent(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        recordPageEvent(pageName, PickupPreReqMetricsDelegateImpl.START);
    }

    @Override // com.amazon.rabbit.pickup.metrics.NodeMetricsHelping
    public void recordTappedUIEvent(String uiName) {
        Intrinsics.checkNotNullParameter(uiName, "uiName");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, uiName);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, this.WORKFLOW_TYPE);
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    @Override // com.amazon.rabbit.pickup.metrics.NodeMetricsHelping
    public void recordWorkflowEndMetric(String tsmsSessionId) {
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, this.WORKFLOW_TYPE);
        rabbitMetric.addAttribute(EventAttributes.TSMS_SESSION_ID, tsmsSessionId);
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    @Override // com.amazon.rabbit.pickup.metrics.NodeMetricsHelping
    public void recordWorkflowStartMetric(String tsmsSessionId) {
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_STARTED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, this.WORKFLOW_TYPE);
        rabbitMetric.addAttribute(EventAttributes.TSMS_SESSION_ID, tsmsSessionId);
        mobileAnalyticsHelper.record(rabbitMetric);
    }
}
