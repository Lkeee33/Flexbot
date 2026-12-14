package com.amazon.lastmile.mobile.time;

import com.amazon.lastmile.mobile.analytics.minerva.MinervaAnalyticsClientFactory;
import com.amazon.lastmile.mobile.analytics.minerva.MinervaFactoryConfig;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidTimeProviderComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0017¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/time/AndroidTimeProviderComponent;", "", "provideTimeProvider", "Lcom/amazon/lastmile/mobile/time/TimeProvider;", "sources", "", "Lcom/amazon/lastmile/mobile/time/TimeProviderSource;", "factory", "Lcom/amazon/lastmile/mobile/analytics/minerva/MinervaAnalyticsClientFactory;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AndroidTimeProviderComponent {

    /* JADX INFO: compiled from: AndroidTimeProviderComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static TimeProvider provideTimeProvider(AndroidTimeProviderComponent androidTimeProviderComponent, Set<? extends TimeProviderSource> sources, MinervaAnalyticsClientFactory factory) {
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return AndroidTimeProviderComponent.super.provideTimeProvider(sources, factory);
        }
    }

    default TimeProvider provideTimeProvider(Set<? extends TimeProviderSource> sources, MinervaAnalyticsClientFactory factory) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new TimeProviderImpl(sources, factory.createAnalyticsClient(new MinervaFactoryConfig(new MinervaFactoryConfig.Config("ymbjs3z9", "kenr/2/02330660"), null, 2, null)));
    }
}
