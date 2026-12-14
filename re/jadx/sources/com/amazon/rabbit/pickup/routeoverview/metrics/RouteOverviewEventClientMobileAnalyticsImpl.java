package com.amazon.rabbit.pickup.routeoverview.metrics;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteOverviewEvent.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEventClientMobileAnalyticsImpl;", "Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEventClient;", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "send", "", "event", "Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteOverviewEventClientMobileAnalyticsImpl implements RouteOverviewEventClient {
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public RouteOverviewEventClientMobileAnalyticsImpl(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    @Override // com.amazon.rabbit.pickup.routeoverview.metrics.RouteOverviewEventClient
    public void send(RouteOverviewEvent event) {
        RabbitMetric rabbitMetric;
        Intrinsics.checkNotNullParameter(event, "event");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        if (event instanceof RouteOverviewEvent.RouteOverviewCompleted) {
            rabbitMetric = new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW).addSuccessMetric(((RouteOverviewEvent.RouteOverviewCompleted) event).isSuccessful());
        } else if (event instanceof RouteOverviewEvent.RouteOverviewPageLoaded) {
            rabbitMetric = new RabbitMetric(EventNames.APP_LOADED_PAGE).addAttribute(EventAttributes.PAGE_LOADED, ((RouteOverviewEvent.RouteOverviewPageLoaded) event).getPageName());
        } else if (event instanceof RouteOverviewEvent.RouteOverviewStarted) {
            rabbitMetric = new RabbitMetric(EventNames.USER_STARTED_WORKFLOW);
        } else {
            if (!(event instanceof RouteOverviewEvent.RouteOverviewUpdated)) {
                throw new NoWhenBranchMatchedException();
            }
            rabbitMetric = new RabbitMetric(EventNames.USER_UPDATED_WORKFLOW);
        }
        if (event.getWorkflowType() != null) {
            rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, event.getWorkflowType());
        }
        if (event.getDescription() != null) {
            rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, event.getDescription());
        }
        mobileAnalyticsHelper.record(rabbitMetric);
    }
}
