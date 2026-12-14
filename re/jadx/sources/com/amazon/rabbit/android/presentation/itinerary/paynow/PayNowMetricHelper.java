package com.amazon.rabbit.android.presentation.itinerary.paynow;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayNowMetricHelper.kt */
/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0002J\u001a\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\bJ\u001a\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u0012\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/paynow/PayNowMetricHelper;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "badgeShownKeys", "", "", "lastRouteId", "resetIfRouteChanged", "", "routeId", "recordPaidFullBadgeShown", "stopKey", "recordPaidFullDeliveryShown", "recordDualPayment", "paymentMethod", "recordPaidFullRejected", "Companion", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayNowMetricHelper {
    private static final String PAID_FULL_DELIVERY_SHOWN = "PAID_FULL_DELIVERY_SHOWN";
    private static final String PAID_FULL_DUAL_PAYMENT = "PAID_FULL_DUAL_PAYMENT";
    private static final String PAID_FULL_ITINERARY_SHOWN = "PAID_FULL_ITINERARY_SHOWN";
    private static final String PAID_FULL_REJECTED = "PAID_FULL_REJECTED";
    private final Set<String> badgeShownKeys;
    private String lastRouteId;
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public PayNowMetricHelper(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
        this.badgeShownKeys = new LinkedHashSet();
    }

    private final void resetIfRouteChanged(String routeId) {
        if (routeId == null || Intrinsics.areEqual(routeId, this.lastRouteId)) {
            return;
        }
        this.badgeShownKeys.clear();
        this.lastRouteId = routeId;
    }

    public final void recordDualPayment(String stopKey, String paymentMethod) {
        if (stopKey == null) {
            stopKey = "";
        }
        RabbitMetric rabbitMetricAddAttribute = new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW).addAttribute(EventAttributes.WORKFLOW_TYPE, PAID_FULL_DUAL_PAYMENT).addAttribute(EventAttributes.STOP_ID, stopKey);
        EventAttributes eventAttributes = EventAttributes.PAYMENT_METHOD;
        if (paymentMethod == null) {
            paymentMethod = "";
        }
        this.mobileAnalyticsHelper.record(rabbitMetricAddAttribute.addAttribute(eventAttributes, paymentMethod));
    }

    public final void recordPaidFullBadgeShown(String stopKey, String routeId) {
        resetIfRouteChanged(routeId);
        if (stopKey == null) {
            stopKey = "";
        }
        if (stopKey.length() <= 0 || this.badgeShownKeys.add(stopKey)) {
            this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT).addAttribute(EventAttributes.UI_ELEMENT, PAID_FULL_ITINERARY_SHOWN).addAttribute(EventAttributes.STOP_ID, stopKey));
        }
    }

    public final void recordPaidFullDeliveryShown(String stopKey) {
        if (stopKey == null) {
            stopKey = "";
        }
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_LOADED_PAGE).addAttribute(EventAttributes.PAGE_LOADED, "DeliveryStopArrival").addAttribute(EventAttributes.DESCRIPTION, PAID_FULL_DELIVERY_SHOWN).addAttribute(EventAttributes.STOP_ID, stopKey).addMetric(EventMetrics.SUCCESS, true));
    }

    public final void recordPaidFullRejected(String stopKey) {
        if (stopKey == null) {
            stopKey = "";
        }
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW).addAttribute(EventAttributes.WORKFLOW_TYPE, PAID_FULL_REJECTED).addAttribute(EventAttributes.STOP_ID, stopKey));
    }
}
