package com.amazon.rabbit.android.onroad.core.maps.upnext;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpNextMetricHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/maps/upnext/UpNextMetricHelper;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordTimeWindowIconDisplayedEvent", "", "recordTimeWindowIconNotDisplayedForAlwaysOpenedStop", "stopId", "", "addressId", "businessHourString", "Companion", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class UpNextMetricHelper {
    private static final String TIME_WINDOW_MAP_ICONOGRAPHY_DISPLAYED = "time_window_map_iconography_displayed";
    private static final String TIME_WINDOW_SCHEDULED_MAP_PIN = "time_window_scheduled_map_pin";
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public UpNextMetricHelper(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public final void recordTimeWindowIconDisplayedEvent() {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, TIME_WINDOW_MAP_ICONOGRAPHY_DISPLAYED);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, TIME_WINDOW_SCHEDULED_MAP_PIN);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordTimeWindowIconNotDisplayedForAlwaysOpenedStop(String stopId, String addressId, String businessHourString) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(businessHourString, "businessHourString");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addSuccessMetric(false);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, TIME_WINDOW_MAP_ICONOGRAPHY_DISPLAYED);
        rabbitMetric.addAttribute(EventAttributes.STOP_ID, stopId);
        rabbitMetric.addAttribute(EventAttributes.ADDRESS_ID, addressId);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, businessHourString);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }
}
