package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailDrawerInterface.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/DetailDrawerHost;", "", "getUiFeatureTypeMetricAttribute", "Lcom/amazon/rabbit/android/stopdetail/HostScreenTag;", "toggleDetailDrawer", "", "isAnyButtonVisible", "", "launchUndeliverableFlow", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DetailDrawerHost {

    /* JADX INFO: compiled from: DetailDrawerInterface.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void launchUndeliverableFlow(DetailDrawerHost detailDrawerHost, StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
            Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
            DetailDrawerHost.super.launchUndeliverableFlow(stopKeysAndSubstopKeys);
        }
    }

    HostScreenTag getUiFeatureTypeMetricAttribute();

    boolean isAnyButtonVisible();

    default void launchUndeliverableFlow(StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
    }

    void toggleDetailDrawer();
}
