package com.amazon.rabbit.android.data.safety.telematics.analytics;

import com.amazon.geo.routingv2.eventinterface.events.SpeedLimit;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapSpeedLimitAnalytics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/safety/telematics/analytics/MapSpeedLimitAnalytics;", "", "recordValidMapsSpeedLimit", "", "speedLimit", "Lcom/amazon/geo/routingv2/eventinterface/events/SpeedLimit;", "recordInvalidMapsSpeedLimit", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapSpeedLimitAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final double KPH_TO_MPS_CONVERSION_FACTOR = 0.27778d;
    public static final double MPH_TO_MPS_CONVERSION_FACTOR = 0.44704d;

    /* JADX INFO: compiled from: MapSpeedLimitAnalytics.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/data/safety/telematics/analytics/MapSpeedLimitAnalytics$Companion;", "", "<init>", "()V", "MPH_TO_MPS_CONVERSION_FACTOR", "", "KPH_TO_MPS_CONVERSION_FACTOR", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final double KPH_TO_MPS_CONVERSION_FACTOR = 0.27778d;
        public static final double MPH_TO_MPS_CONVERSION_FACTOR = 0.44704d;

        private Companion() {
        }
    }

    void recordInvalidMapsSpeedLimit(SpeedLimit speedLimit);

    void recordValidMapsSpeedLimit(SpeedLimit speedLimit);
}
