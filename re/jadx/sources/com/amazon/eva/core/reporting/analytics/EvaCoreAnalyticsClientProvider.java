package com.amazon.eva.core.reporting.analytics;

import com.amazon.eva.core.reporting.metrics.EvaCoreEvent;
import com.amazon.lastmile.mobile.analytics.AnalyticsClient;
import com.amazon.lastmile.mobile.analytics.minerva.MinervaAnalyticsClientFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvaCoreAnalyticsClientProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0017¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/reporting/analytics/EvaCoreAnalyticsClientProvider;", "", "provideEvaCoreAnalyticsClient", "Lcom/amazon/lastmile/mobile/analytics/AnalyticsClient;", "Lcom/amazon/eva/core/reporting/metrics/EvaCoreEvent;", "factory", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaAnalyticsClientFactory;", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EvaCoreAnalyticsClientProvider {

    /* JADX INFO: compiled from: EvaCoreAnalyticsClientProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static AnalyticsClient<EvaCoreEvent> provideEvaCoreAnalyticsClient(EvaCoreAnalyticsClientProvider evaCoreAnalyticsClientProvider, MinervaAnalyticsClientFactory factory) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            return EvaCoreAnalyticsClientProvider.super.provideEvaCoreAnalyticsClient(factory);
        }
    }

    default AnalyticsClient<EvaCoreEvent> provideEvaCoreAnalyticsClient(MinervaAnalyticsClientFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return factory.createAnalyticsClient("8hqrc81s", "767a/2/02330460");
    }
}
