package com.amazon.rabbit.android.presentation.support;

import com.amazon.lastmile.mobile.analytics.AnalyticsClient;
import com.amazon.lastmile.mobile.analytics.minerva.MinervaAnalyticsClientFactory;
import com.amazon.lastmile.mobile.analytics.minerva.MinervaFactoryConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DslpFallbackMetricsModule.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0017¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/support/DslpFallbackMetricsModule;", "", "provideDslpFallbackAnalyticsClient", "Lcom/amazon/lastmile/mobile/analytics/AnalyticsClient;", "Lcom/amazon/rabbit/android/presentation/support/DslpFallbackEvent;", "factory", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaAnalyticsClientFactory;", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DslpFallbackMetricsModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: DslpFallbackMetricsModule.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/support/DslpFallbackMetricsModule$Companion;", "", "<init>", "()V", "GROUP_ID", "", "PROD_SCHEMA_ID", "GAMMA_SCHEMA_ID", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String GAMMA_SCHEMA_ID = "iiqa/2/02330460";
        private static final String GROUP_ID = "ozv8w02f";
        private static final String PROD_SCHEMA_ID = "aw9k/2/01330470";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DslpFallbackMetricsModule.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static AnalyticsClient<DslpFallbackEvent> provideDslpFallbackAnalyticsClient(DslpFallbackMetricsModule dslpFallbackMetricsModule, MinervaAnalyticsClientFactory factory) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            return DslpFallbackMetricsModule.super.provideDslpFallbackAnalyticsClient(factory);
        }
    }

    default AnalyticsClient<DslpFallbackEvent> provideDslpFallbackAnalyticsClient(MinervaAnalyticsClientFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return factory.createAnalyticsClient(new MinervaFactoryConfig(new MinervaFactoryConfig.Config("ozv8w02f", "aw9k/2/01330470"), new MinervaFactoryConfig.Config("ozv8w02f", "iiqa/2/02330460")));
    }
}
