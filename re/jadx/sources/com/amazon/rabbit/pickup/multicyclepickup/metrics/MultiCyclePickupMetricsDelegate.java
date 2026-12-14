package com.amazon.rabbit.pickup.multicyclepickup.metrics;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiCyclePickupMetricsDelegate.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0004\u0014\u0015\u0016\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/metrics/MultiCyclePickupMetricsDelegate;", "Lcom/amazon/rabbit/pickup/multicyclepickup/metrics/MultiCyclePickupMetricsHelping;", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "getMobileAnalyticsHelper", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "recordPageStartedEvent", "", "pageName", "", "recordPageFinishedEvent", "recordTappedUIEvent", "uiName", "recordUserStartedWorkflow", MetricsConstants.DESCRIPTION, "recordUserUpdatedWorkflow", "recordUserCompletedWorkflow", "recordPageEvent", "UIELEMENT", "PAGE", "WORKFLOW_TYPE", "METRICS_DESCRIPTION_TYPE", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MultiCyclePickupMetricsDelegate implements MultiCyclePickupMetricsHelping {
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    /* JADX INFO: compiled from: MultiCyclePickupMetricsDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/metrics/MultiCyclePickupMetricsDelegate$METRICS_DESCRIPTION_TYPE;", "", "<init>", "()V", "Companion", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class METRICS_DESCRIPTION_TYPE {
        public static final String ASSIGNED_MORE_ITINERARY = "ASSIGNED_MORE_ITINERARY";
        public static final String FINISH_WORK = "FINISH_WORK";
        public static final String ROUTE_COMPLETED = "ROUTE_COMPLETED";
        public static final String STARTED = "STARTED";
        public static final String TIME_OUT = "TIME_OUT";
        public static final String TSMS_UPDATE_SESSION = "TSMS_UPDATE_SESSION";
    }

    /* JADX INFO: compiled from: MultiCyclePickupMetricsDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/metrics/MultiCyclePickupMetricsDelegate$PAGE;", "", "<init>", "()V", "Companion", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class PAGE {
        public static final String TIMEOUT = "TIMEOUT";
        public static final String WAITING_FOR_ROUTE = "WAITING_FOR_ROUTE";
    }

    /* JADX INFO: compiled from: MultiCyclePickupMetricsDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/metrics/MultiCyclePickupMetricsDelegate$UIELEMENT;", "", "<init>", "()V", "Companion", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class UIELEMENT {
        public static final String LOADING_SCREEN_END_WORK = "LOADING_SCREEN_END_WORK";
        public static final String SEARCH_FOR_ROUTE = "SEARCH_FOR_ROUTE";
        public static final String TIMEOUT_SCREEN_END_WORK = "TIMEOUT_SCREEN_END_WORK";
    }

    /* JADX INFO: compiled from: MultiCyclePickupMetricsDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/metrics/MultiCyclePickupMetricsDelegate$WORKFLOW_TYPE;", "", "<init>", "()V", "Companion", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class WORKFLOW_TYPE {
        public static final String MULTI_CYCLE_PICKUP = "MULTI_CYCLE_PICKUP";
    }

    @Inject
    public MultiCyclePickupMetricsDelegate(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    private final void recordPageEvent(String pageName, String description) {
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_LOADED_PAGE);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, description);
        rabbitMetric.addAttribute(EventAttributes.PAGE_LOADED, pageName);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, WORKFLOW_TYPE.MULTI_CYCLE_PICKUP);
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final MobileAnalyticsHelper getMobileAnalyticsHelper() {
        return this.mobileAnalyticsHelper;
    }

    @Override // com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsHelping
    public void recordPageFinishedEvent(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        recordPageEvent(pageName, PickupPreReqMetricsDelegateImpl.FINISH);
    }

    @Override // com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsHelping
    public void recordPageStartedEvent(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        recordPageEvent(pageName, PickupPreReqMetricsDelegateImpl.START);
    }

    @Override // com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsHelping
    public void recordTappedUIEvent(String uiName) {
        Intrinsics.checkNotNullParameter(uiName, "uiName");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, uiName);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, WORKFLOW_TYPE.MULTI_CYCLE_PICKUP);
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    @Override // com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsHelping
    public void recordUserCompletedWorkflow(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, description);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, WORKFLOW_TYPE.MULTI_CYCLE_PICKUP);
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    @Override // com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsHelping
    public void recordUserStartedWorkflow(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_STARTED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, description);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, WORKFLOW_TYPE.MULTI_CYCLE_PICKUP);
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    @Override // com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsHelping
    public void recordUserUpdatedWorkflow(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_UPDATED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, description);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, WORKFLOW_TYPE.MULTI_CYCLE_PICKUP);
        mobileAnalyticsHelper.record(rabbitMetric);
    }
}
