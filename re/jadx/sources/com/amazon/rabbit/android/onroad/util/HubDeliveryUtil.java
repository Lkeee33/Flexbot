package com.amazon.rabbit.android.onroad.util;

import com.amazon.lastmile.itinerary.models.bundles.StopBundle;
import com.amazon.lastmile.itinerary.models.bundles.StopBundleHelper;
import com.amazon.rabbit.android.business.forwardnode.MMOTGate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HubDeliveryUtil.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/util/HubDeliveryUtil;", "", "mmotGate", "Lcom/amazon/rabbit/android/business/forwardnode/MMOTGate;", "<init>", "(Lcom/amazon/rabbit/android/business/forwardnode/MMOTGate;)V", "isHubDeliveryFlowForTimeWindow", "", "stopBundle", "Lcom/amazon/lastmile/itinerary/models/bundles/StopBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/StopBundle;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HubDeliveryUtil {
    private final MMOTGate mmotGate;

    @Inject
    public HubDeliveryUtil(MMOTGate mmotGate) {
        Intrinsics.checkNotNullParameter(mmotGate, "mmotGate");
        this.mmotGate = mmotGate;
    }

    public final boolean isHubDeliveryFlowForTimeWindow(StopBundle stopBundle) {
        Intrinsics.checkNotNullParameter(stopBundle, "stopBundle");
        return this.mmotGate.isTimeWindowForHubDeliveryEnabled() && StopBundleHelper.isHubDelivery(stopBundle);
    }
}
