package com.amazon.lastmile.itinerary.metrics;

import com.amazon.lastmile.mobile.analytics.AnalyticsClient;
import com.amazon.lastmile.mobile.analytics.minerva.MinervaAnalyticsClientFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItinerarySyncAnalyticsEventComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0017¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/itinerary/metrics/ItinerarySyncAnalyticsEventComponent;", "", "providesItinerarySyncAnalyticsEvent", "Lcom/amazon/lastmile/mobile/analytics/AnalyticsClient;", "Lcom/amazon/lastmile/itinerary/metrics/ItinerarySyncEvent;", "factory", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaAnalyticsClientFactory;", "itinerary-metrics-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ItinerarySyncAnalyticsEventComponent {

    /* JADX INFO: compiled from: ItinerarySyncAnalyticsEventComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static AnalyticsClient<ItinerarySyncEvent> providesItinerarySyncAnalyticsEvent(ItinerarySyncAnalyticsEventComponent itinerarySyncAnalyticsEventComponent, MinervaAnalyticsClientFactory factory) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            return ItinerarySyncAnalyticsEventComponent.super.providesItinerarySyncAnalyticsEvent(factory);
        }
    }

    default AnalyticsClient<ItinerarySyncEvent> providesItinerarySyncAnalyticsEvent(MinervaAnalyticsClientFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return factory.createAnalyticsClient("n1uxbqdj", "n1b8/2/02330460");
    }
}
