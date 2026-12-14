package com.amazon.rabbit.android.presentation.highvolumestop;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HighVolumeStopMetricHelper.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\n\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\u000b\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/highvolumestop/HighVolumeStopMetricHelper;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordHighVolumeScanSectionDisplay", "", "routeId", "", "recordHighVolumeStopDialogDisplay", "recordHighVolumeStopDialogButtonClick", "uiElement", "Companion", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HighVolumeStopMetricHelper {
    public static final String HIGH_VOLUME_ELEMENT = "high_volume_stop";
    private static final String HIGH_VOLUME_ITINERARY_DIALOG = "high_volume_itinerary_dialog";
    public static final String SELECTED_STOP_ELEMENT = "selected_stop";
    private static final String SMART_STOPS_FEATURE = "smart_stops";
    private static final String SMART_STOP_SCAN_SECTION = "smart_stop_scan_section";
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public HighVolumeStopMetricHelper(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public final void recordHighVolumeScanSectionDisplay(String routeId) {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, SMART_STOP_SCAN_SECTION);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, SMART_STOPS_FEATURE);
        rabbitMetric.addAttribute(EventAttributes.ROUTE_ID, routeId);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordHighVolumeStopDialogButtonClick(String routeId, String uiElement) {
        Intrinsics.checkNotNullParameter(uiElement, "uiElement");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, uiElement);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, SMART_STOPS_FEATURE);
        rabbitMetric.addAttribute(EventAttributes.ROUTE_ID, routeId);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }

    public final void recordHighVolumeStopDialogDisplay(String routeId) {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_DISPLAYED_DIALOG);
        rabbitMetric.addAttribute(EventAttributes.DIALOG_TYPE, HIGH_VOLUME_ITINERARY_DIALOG);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, SMART_STOPS_FEATURE);
        rabbitMetric.addAttribute(EventAttributes.ROUTE_ID, routeId);
        this.mobileAnalyticsHelper.record(rabbitMetric);
    }
}
