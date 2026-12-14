package com.amazon.rabbit.android.data.swa;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipperPickupContainerWorkflowGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0014\u0010\t\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/data/swa/ShipperPickupContainerWorkflowGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isContainerManualEntryFlowEnabled", "", "()Z", "isSkippedContainerStationPickup", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ShipperPickupContainerWorkflowGate {
    public static final int $stable = 8;
    private final WeblabManager weblabManager;

    @Inject
    public ShipperPickupContainerWorkflowGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    public boolean isContainerManualEntryFlowEnabled() {
        if (this.weblabManager.isTreatment(Weblab.RABBIT_ANDROID_SWA_CONTAINERS_MANUAL_ENTRY, new String[0])) {
            RLog.i("ShipperPickupContainerWorkflowGate", "Enabling SWA Containers Manual Entry flow because Weblab is ON", (Throwable) null);
            return true;
        }
        RLog.i("ShipperPickupContainerWorkflowGate", "Disabling SWA Containers Manual entry because Weblab is OFF", (Throwable) null);
        return false;
    }

    public boolean isSkippedContainerStationPickup() {
        if (this.weblabManager.isTreatment(Weblab.RABBIT_ANDROID_SWA_CONTAINERS_STATION_PICKUP_SKIPPED, new String[0])) {
            RLog.i("ShipperPickupContainerWorkflowGate", "Enabling SWA Containers Station Pickup Skipped because Weblab is ON", (Throwable) null);
            return true;
        }
        RLog.i("ShipperPickupContainerWorkflowGate", "Disabling SWA Containers Station Pickup Skipped because Weblab is OFF", (Throwable) null);
        return false;
    }
}
