package com.amazon.flex.scheduling.data.instantoffers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstantOfferMapOverlayMetrics.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMapOverlayMetrics;", "", "<init>", "()V", "invalidAccessPointData", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "invalidAccessPointLookupFailed", "appSyncedMapOverlaysSuccess", "appSyncedMapOverlaysFailure", EzetapConstants.CODE, "", "appSyncedMapOverlaysException", "exceptionName", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InstantOfferMapOverlayMetrics {
    public static final int $stable = 0;
    public static final InstantOfferMapOverlayMetrics INSTANCE = new InstantOfferMapOverlayMetrics();

    private InstantOfferMapOverlayMetrics() {
    }

    public final RabbitMetric appSyncedMapOverlaysException(String exceptionName) {
        Intrinsics.checkNotNullParameter(exceptionName, "exceptionName");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_PERFORMED_SYNC);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, "InstantOffers");
        rabbitMetric.addAttribute(EventAttributes.TYPE, InstantOfferMetricKeys.TYPE_MAP_OVERLAYS);
        rabbitMetric.addAttribute(EventAttributes.CAUGHT_EXCEPTION_CLASS, exceptionName);
        rabbitMetric.addAttribute(EventAttributes.SDK, "FSOffers");
        rabbitMetric.addMetric(EventMetrics.SUCCESS, false);
        return rabbitMetric;
    }

    public final RabbitMetric appSyncedMapOverlaysFailure(int code) {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_PERFORMED_SYNC);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, "InstantOffers");
        rabbitMetric.addAttribute(EventAttributes.TYPE, InstantOfferMetricKeys.TYPE_MAP_OVERLAYS);
        rabbitMetric.addAttribute(EventAttributes.SDK, "FSOffers");
        rabbitMetric.addAttribute(EventAttributes.CODE, String.valueOf(code));
        rabbitMetric.addMetric(EventMetrics.SUCCESS, false);
        return rabbitMetric;
    }

    public final RabbitMetric appSyncedMapOverlaysSuccess() {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_PERFORMED_SYNC);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, "InstantOffers");
        rabbitMetric.addAttribute(EventAttributes.TYPE, InstantOfferMetricKeys.TYPE_MAP_OVERLAYS);
        rabbitMetric.addAttribute(EventAttributes.SDK, "FSOffers");
        rabbitMetric.addMetric(EventMetrics.SUCCESS, true);
        return rabbitMetric;
    }

    public final RabbitMetric invalidAccessPointData(String accessPointId) {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_HAS_INVALID_DATA);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, "InstantOffers");
        rabbitMetric.addAttribute(EventAttributes.ERROR_TYPE, InstantOfferMetricKeys.ErrorSource.GET_MAPS_OVERLAYS.getValue());
        rabbitMetric.addAttribute(EventAttributes.CAUGHT_EXCEPTION_MESSAGE, InstantOfferMetricKeys.MAP_OVERLAY_INVALID_ACCESS_POINT);
        if (accessPointId != null) {
            rabbitMetric.addAttribute(EventAttributes.ACCESS_POINT_ID, accessPointId);
        }
        rabbitMetric.addAttribute(EventAttributes.SDK, "FSOffers");
        return rabbitMetric;
    }

    public final RabbitMetric invalidAccessPointLookupFailed(String accessPointId) {
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_HAS_INVALID_DATA);
        rabbitMetric.addAttribute(EventAttributes.UI_FEATURE_TYPE, "InstantOffers");
        rabbitMetric.addAttribute(EventAttributes.ERROR_TYPE, InstantOfferMetricKeys.ErrorSource.ACCESS_POINT_DETAILS.getValue());
        rabbitMetric.addAttribute(EventAttributes.CAUGHT_EXCEPTION_MESSAGE, InstantOfferMetricKeys.ACCESS_POINT_CACHE_NOT_PRESENT);
        if (accessPointId != null) {
            rabbitMetric.addAttribute(EventAttributes.ACCESS_POINT_ID, accessPointId);
        }
        rabbitMetric.addAttribute(EventAttributes.SDK, "FSOffers");
        return rabbitMetric;
    }
}
