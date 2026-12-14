package com.amazon.lastmile.incidentreport.analytics;

import com.amazon.lastmile.mobile.analytics.AnalyticsClient;
import com.amazon.lastmile.mobile.analytics.minerva.MinervaAnalyticsClientFactory;
import com.amazon.lastmile.mobile.analytics.minerva.MinervaFactoryConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetricComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0017¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/analytics/AnalyticsClientProvider;", "", "provideIncidentReportMetricAnalyticsClient", "Lcom/amazon/lastmile/mobile/analytics/AnalyticsClient;", "Lcom/amazon/lastmile/incidentreport/analytics/IncidentReportMetric;", "factory", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaAnalyticsClientFactory;", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AnalyticsClientProvider {

    /* JADX INFO: compiled from: MetricComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static AnalyticsClient<IncidentReportMetric> provideIncidentReportMetricAnalyticsClient(AnalyticsClientProvider analyticsClientProvider, MinervaAnalyticsClientFactory factory) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            return AnalyticsClientProvider.super.provideIncidentReportMetricAnalyticsClient(factory);
        }
    }

    default AnalyticsClient<IncidentReportMetric> provideIncidentReportMetricAnalyticsClient(MinervaAnalyticsClientFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return factory.createAnalyticsClient(new MinervaFactoryConfig(new MinervaFactoryConfig.Config("7r9ztcdc", "b5np/2/05330460"), new MinervaFactoryConfig.Config("7r9ztcdc", "bh31/2/02330460")));
    }
}
