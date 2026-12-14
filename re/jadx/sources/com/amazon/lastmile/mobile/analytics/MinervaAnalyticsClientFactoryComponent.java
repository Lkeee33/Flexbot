package com.amazon.lastmile.mobile.analytics;

import com.amazon.lastmile.mobile.analytics.common.CommonAttributes;
import com.amazon.lastmile.mobile.analytics.minerva.MinervaAnalyticsClientFactory;
import com.amazon.lastmile.mobile.analytics.minerva.MinervaMetricsEventFactoryDelegate;
import com.amazon.lastmile.mobile.analytics.minerva.RealMinervaAnalyticsClientFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinervaAnalyticsClientFactoryComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0017¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/analytics/MinervaAnalyticsClientFactoryComponent;", "", "provideMinervaAnalyticsClientFactory", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaAnalyticsClientFactory;", "factory", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaMetricsEventFactoryDelegate;", "platformAttributes", "Lcom/amazon/lastmile/mobile/analytics/PlatformAttributes;", "commonAttributes", "Lcom/amazon/lastmile/mobile/analytics/common/CommonAttributes;", "appAnalyticsFlavorProvider", "Lcom/amazon/lastmile/mobile/analytics/AppAnalyticsFlavorProvider;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MinervaAnalyticsClientFactoryComponent {

    /* JADX INFO: compiled from: MinervaAnalyticsClientFactoryComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static MinervaAnalyticsClientFactory provideMinervaAnalyticsClientFactory(MinervaAnalyticsClientFactoryComponent minervaAnalyticsClientFactoryComponent, MinervaMetricsEventFactoryDelegate factory, PlatformAttributes platformAttributes, CommonAttributes commonAttributes, AppAnalyticsFlavorProvider appAnalyticsFlavorProvider) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(platformAttributes, "platformAttributes");
            Intrinsics.checkNotNullParameter(commonAttributes, "commonAttributes");
            Intrinsics.checkNotNullParameter(appAnalyticsFlavorProvider, "appAnalyticsFlavorProvider");
            return MinervaAnalyticsClientFactoryComponent.super.provideMinervaAnalyticsClientFactory(factory, platformAttributes, commonAttributes, appAnalyticsFlavorProvider);
        }
    }

    default MinervaAnalyticsClientFactory provideMinervaAnalyticsClientFactory(MinervaMetricsEventFactoryDelegate factory, PlatformAttributes platformAttributes, CommonAttributes commonAttributes, AppAnalyticsFlavorProvider appAnalyticsFlavorProvider) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(platformAttributes, "platformAttributes");
        Intrinsics.checkNotNullParameter(commonAttributes, "commonAttributes");
        Intrinsics.checkNotNullParameter(appAnalyticsFlavorProvider, "appAnalyticsFlavorProvider");
        return new RealMinervaAnalyticsClientFactory(factory, platformAttributes, commonAttributes, appAnalyticsFlavorProvider);
    }
}
