package com.amazon.flex.scheduling.reservations.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReservationsMetricsHelper.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/metrics/ReservationMetric;", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "Lcom/amazon/rabbitmobilemetrics/keys/EventNames;", "<init>", "(Lcom/amazon/rabbitmobilemetrics/keys/EventNames;)V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReservationMetric extends RabbitMetric {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReservationMetric(EventNames eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        addAttribute(EventAttributes.SDK, "FSSchedule");
    }
}
