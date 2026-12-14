package com.amazon.flex.scheduling.data.instantoffers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealTimeAvailabilityMetrics.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ%\u0010\f\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\n¢\u0006\u0002\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/RealTimeAvailabilityMetrics;", "", "<init>", "()V", "appSyncedAvailabilityMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "isAvailable", "", "success", "syncSource", "Lcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$ToggleSource;", "(Ljava/lang/Boolean;ZLcom/amazon/flex/scheduling/data/instantoffers/InstantOfferMetricKeys$ToggleSource;)Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "appSetAvailabilityMetric", "toggleSource", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RealTimeAvailabilityMetrics {
    public static final int $stable = 0;
    public static final RealTimeAvailabilityMetrics INSTANCE = new RealTimeAvailabilityMetrics();

    private RealTimeAvailabilityMetrics() {
    }

    public final RabbitMetric appSetAvailabilityMetric(Boolean isAvailable, boolean success, InstantOfferMetricKeys.ToggleSource toggleSource) {
        Intrinsics.checkNotNullParameter(toggleSource, "toggleSource");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_ENABLED_INSTANT_OFFERS);
        rabbitMetric.addAttribute(EventAttributes.TYPE, InstantOfferMetricKeys.TYPE_SET_AVAILABILITY);
        rabbitMetric.addAttribute(EventAttributes.SDK, "FSOffers");
        rabbitMetric.addMetric(EventMetrics.SUCCESS, success);
        rabbitMetric.addAttribute(EventAttributes.ACTION_SOURCE, toggleSource.getValue());
        rabbitMetric.addAttribute(EventAttributes.STATUS, InstantOfferMetricKeys.IOStatus.INSTANCE.getIOStatus(isAvailable).getValue());
        return rabbitMetric;
    }

    public final RabbitMetric appSyncedAvailabilityMetric(Boolean isAvailable, boolean success, InstantOfferMetricKeys.ToggleSource syncSource) {
        Intrinsics.checkNotNullParameter(syncSource, "syncSource");
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_PERFORMED_SYNC);
        rabbitMetric.addAttribute(EventAttributes.TYPE, InstantOfferMetricKeys.TYPE_GET_AVAILABILITY);
        rabbitMetric.addAttribute(EventAttributes.SDK, "FSOffers");
        rabbitMetric.addMetric(EventMetrics.SUCCESS, success);
        rabbitMetric.addAttribute(EventAttributes.ACTION_SOURCE, syncSource.getValue());
        rabbitMetric.addAttribute(EventAttributes.STATUS, InstantOfferMetricKeys.IOStatus.INSTANCE.getIOStatus(isAvailable).getValue());
        return rabbitMetric;
    }
}
