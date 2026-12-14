package com.amazon.lastmile.mobile.analytics;

import com.amazon.majixplatform.featureflag.FeatureFlaggingImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AppAnalyticsFlavorProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/analytics/AppAnalyticsFlavorProvider;", "", "flavor", "Lcom/amazon/lastmile/mobile/analytics/AppAnalyticsFlavorProvider$Flavor;", "getFlavor", "()Lcom/amazon/lastmile/mobile/analytics/AppAnalyticsFlavorProvider$Flavor;", "Flavor", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AppAnalyticsFlavorProvider {

    /* JADX INFO: compiled from: AppAnalyticsFlavorProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/lastmile/mobile/analytics/AppAnalyticsFlavorProvider$Flavor;", "", "<init>", "(Ljava/lang/String;I)V", "PROD", FeatureFlaggingImpl.GAMMA_ENVIRONMENT, "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Flavor {
        PROD,
        GAMMA;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Flavor> getEntries() {
            return $ENTRIES;
        }
    }

    Flavor getFlavor();
}
