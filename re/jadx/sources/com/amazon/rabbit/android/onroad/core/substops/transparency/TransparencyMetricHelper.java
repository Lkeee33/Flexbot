package com.amazon.rabbit.android.onroad.core.substops.transparency;

import com.amazon.rabbit.android.business.gating.RainierGate;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransparencyMetricHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/substops/transparency/TransparencyMetricHelper;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordLocationExpanderClick", "", "stopId", "", "recordLocationInfoClick", "attributeValue", "recordItinerarySummaryDisplayEvent", "recordLocationPinShown", "workflowType", "Lcom/amazon/rabbit/android/business/gating/RainierGate$Companion$WorkflowType;", "Companion", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TransparencyMetricHelper {
    public static final String ABOUT_STOPS_AND_LOCATIONS_INFO_BUTTON = "ABOUT_STOPS_AND_LOCATIONS_INFO_BUTTON";
    public static final String ARRIVAL_LOCATION_PIN_VISIBILITY_GUARDRAIL = "ARRIVAL_LOCATION_PIN_VISIBILITY_GUARDRAIL";
    public static final String ITINERARY_LIST_GROUP_STOP_EXPANDER = "ITINERARY_LIST_GROUP_STOP_EXPANDER";
    public static final String ITINERARY_SUMMARY_COUNTS_HEADER = "ITINERARY_SUMMARY_COUNTS_HEADER";
    public static final String ITINERARY_SUMMARY_ROUTE_PROGRESS_HEADER = "ITINERARY_SUMMARY_ROUTE_PROGRESS_HEADER";
    public static final String LOCATION_MAP_PIN = "LOCATION_MAP_PIN";
    public static final String TRANSPARENCY_FEATURE_STATUS = "TRANSPARENCY_FEATURE_STATUS";
    public static final String TWO_PERSON_ROUTE_BADGE_DISPLAY = "TWO_PERSON_ROUTE_BADGE_DISPLAY";
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public TransparencyMetricHelper(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public final void recordItinerarySummaryDisplayEvent(String attributeValue) {
        Intrinsics.checkNotNullParameter(attributeValue, "attributeValue");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, attributeValue);
        rabbitMetric.addMetric(EventMetrics.IS_VISIBLE, true);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordLocationExpanderClick(String stopId) {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, ITINERARY_LIST_GROUP_STOP_EXPANDER);
        if (stopId != null) {
            rabbitMetric.addAttribute(EventAttributes.STOP_ID, stopId);
        }
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordLocationInfoClick(String attributeValue) {
        Intrinsics.checkNotNullParameter(attributeValue, "attributeValue");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, attributeValue);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, "ABOUT_STOPS_AND_LOCATIONS_INFO_BUTTON");
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordLocationPinShown(String stopId, RainierGate.Companion.WorkflowType workflowType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, LOCATION_MAP_PIN);
        rabbitMetric.addAttribute(EventAttributes.STOP_ID, stopId);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, workflowType.getTypeString());
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, ARRIVAL_LOCATION_PIN_VISIBILITY_GUARDRAIL);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }
}
