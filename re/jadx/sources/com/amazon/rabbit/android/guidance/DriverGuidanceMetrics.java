package com.amazon.rabbit.android.guidance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverGuidanceMetrics.kt */
/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/guidance/DriverGuidanceMetrics;", "", "<init>", "()V", "recordRequestDriverGuidanceActivityLaunchAttempted", "", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "sourceActivity", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DriverGuidanceMetrics {
    public static final int $stable = 0;
    public static final DriverGuidanceMetrics INSTANCE = new DriverGuidanceMetrics();

    private DriverGuidanceMetrics() {
    }

    @JvmStatic
    public static final void recordRequestDriverGuidanceActivityLaunchAttempted(IRabbitEventClient eventClient, String sourceActivity) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        Intrinsics.checkNotNullParameter(sourceActivity, "sourceActivity");
        eventClient.record(new RabbitMetric(EventNames.ACTIVITY_LAUNCH_ATTEMPTED).addAttribute(EventAttributes.DESCRIPTION, "RequestDriverGuidanceActivity").addAttribute(EventAttributes.SOURCE_ACTIVITY, sourceActivity).addSuccessMetric());
    }
}
