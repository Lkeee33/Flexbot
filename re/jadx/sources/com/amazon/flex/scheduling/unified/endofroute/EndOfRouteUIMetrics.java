package com.amazon.flex.scheduling.unified.endofroute;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndOfRouteUIMetrics.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0005J\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteUIMetrics;", "", "<init>", "()V", "TYPE_END_OF_ROUTE", "", "END_OF_ROUTE_DIALOG", "END_OF_ROUTE_EMPTY_DIALOG", "END_OF_ROUTE_DID_NOT_SHOW", "appLoadedViewWithStationAndIOInfo", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "appLoadedEmptyView", "reason", "appErrorOccurred", "errorMessage", "realTimeAvailabilityStatusUpdated", "isAvailable", "", "availableUntilTime", "", "(ZLjava/lang/Long;)Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EndOfRouteUIMetrics {
    public static final int $stable = 0;
    public static final String END_OF_ROUTE_DIALOG = "EndOfRouteDialog";
    public static final String END_OF_ROUTE_DID_NOT_SHOW = "EndOfRoute did not show Station Info or IO Card : ";
    public static final String END_OF_ROUTE_EMPTY_DIALOG = "EndOfRouteEmptyDialog";
    public static final EndOfRouteUIMetrics INSTANCE = new EndOfRouteUIMetrics();
    public static final String TYPE_END_OF_ROUTE = "EndOfRoute";

    private EndOfRouteUIMetrics() {
    }

    public final RabbitMetric appErrorOccurred(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, TYPE_END_OF_ROUTE);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, END_OF_ROUTE_EMPTY_DIALOG);
        rabbitMetric.addAttribute(EventAttributes.ERROR_TYPE, errorMessage);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, END_OF_ROUTE_DID_NOT_SHOW + errorMessage);
        return rabbitMetric;
    }

    public final RabbitMetric appLoadedEmptyView(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, TYPE_END_OF_ROUTE);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, END_OF_ROUTE_EMPTY_DIALOG);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, END_OF_ROUTE_DID_NOT_SHOW + reason);
        return rabbitMetric;
    }

    public final RabbitMetric appLoadedViewWithStationAndIOInfo() {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, TYPE_END_OF_ROUTE);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, END_OF_ROUTE_DIALOG);
        return rabbitMetric;
    }

    public final RabbitMetric realTimeAvailabilityStatusUpdated(boolean isAvailable, Long availableUntilTime) {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_PERFORMED_DATA_OPERATION);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, TYPE_END_OF_ROUTE);
        rabbitMetric.addAttribute(EventAttributes.STATUS, String.valueOf(isAvailable));
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, "Real Time Availability Status Updated. IsAvailable: " + isAvailable + ", availableUntilTime:" + availableUntilTime);
        return rabbitMetric;
    }
}
