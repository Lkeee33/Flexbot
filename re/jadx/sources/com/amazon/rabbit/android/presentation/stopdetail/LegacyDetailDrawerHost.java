package com.amazon.rabbit.android.presentation.stopdetail;

import com.amazon.rabbit.android.business.stops.StopProvider;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.stopdetail.DetailDrawerHost;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyDetailDrawerHost.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/stopdetail/LegacyDetailDrawerHost;", "Lcom/amazon/rabbit/android/stopdetail/DetailDrawerHost;", "Lcom/amazon/rabbit/android/business/stops/StopProvider;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LegacyDetailDrawerHost extends DetailDrawerHost, StopProvider {

    /* JADX INFO: compiled from: LegacyDetailDrawerHost.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void launchUndeliverableFlow(LegacyDetailDrawerHost legacyDetailDrawerHost, StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
            Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
            LegacyDetailDrawerHost.super.launchUndeliverableFlow(stopKeysAndSubstopKeys);
        }
    }
}
