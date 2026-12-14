package com.amazon.rabbit.smartpackage.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmartPackageContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageContract;", "", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;)V", "getStopKeysAndSubstopKeys", "()Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SmartPackageContract {
    public static final int $stable = 8;
    private final StopKeysAndSubstopKeys stopKeysAndSubstopKeys;

    public SmartPackageContract(StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        this.stopKeysAndSubstopKeys = stopKeysAndSubstopKeys;
    }

    public static /* synthetic */ SmartPackageContract copy$default(SmartPackageContract smartPackageContract, StopKeysAndSubstopKeys stopKeysAndSubstopKeys, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stopKeysAndSubstopKeys = smartPackageContract.stopKeysAndSubstopKeys;
        }
        return smartPackageContract.copy(stopKeysAndSubstopKeys);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
        return this.stopKeysAndSubstopKeys;
    }

    public final SmartPackageContract copy(StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        return new SmartPackageContract(stopKeysAndSubstopKeys);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SmartPackageContract) && Intrinsics.areEqual(this.stopKeysAndSubstopKeys, ((SmartPackageContract) other).stopKeysAndSubstopKeys);
    }

    public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
        return this.stopKeysAndSubstopKeys;
    }

    public int hashCode() {
        return this.stopKeysAndSubstopKeys.hashCode();
    }

    public String toString() {
        return "SmartPackageContract(stopKeysAndSubstopKeys=" + this.stopKeysAndSubstopKeys + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
