package com.amazon.rabbit.android.onroad.presentation.unscan.shim;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnscanPackagesShimBuilder.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unscan/shim/UnscanPackagesShimContract;", "", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "scannedTrIds", "", "", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;Ljava/util/Set;)V", "getStopKeysAndSubstopKeys", "()Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "getScannedTrIds", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnscanPackagesShimContract {
    private final Set<String> scannedTrIds;
    private final StopKeysAndSubstopKeys stopKeysAndSubstopKeys;

    public UnscanPackagesShimContract(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, Set<String> scannedTrIds) {
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        Intrinsics.checkNotNullParameter(scannedTrIds, "scannedTrIds");
        this.stopKeysAndSubstopKeys = stopKeysAndSubstopKeys;
        this.scannedTrIds = scannedTrIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnscanPackagesShimContract copy$default(UnscanPackagesShimContract unscanPackagesShimContract, StopKeysAndSubstopKeys stopKeysAndSubstopKeys, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stopKeysAndSubstopKeys = unscanPackagesShimContract.stopKeysAndSubstopKeys;
        }
        if ((i2 & 2) != 0) {
            set = unscanPackagesShimContract.scannedTrIds;
        }
        return unscanPackagesShimContract.copy(stopKeysAndSubstopKeys, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
        return this.stopKeysAndSubstopKeys;
    }

    public final Set<String> component2() {
        return this.scannedTrIds;
    }

    public final UnscanPackagesShimContract copy(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, Set<String> scannedTrIds) {
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        Intrinsics.checkNotNullParameter(scannedTrIds, "scannedTrIds");
        return new UnscanPackagesShimContract(stopKeysAndSubstopKeys, scannedTrIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnscanPackagesShimContract)) {
            return false;
        }
        UnscanPackagesShimContract unscanPackagesShimContract = (UnscanPackagesShimContract) other;
        return Intrinsics.areEqual(this.stopKeysAndSubstopKeys, unscanPackagesShimContract.stopKeysAndSubstopKeys) && Intrinsics.areEqual(this.scannedTrIds, unscanPackagesShimContract.scannedTrIds);
    }

    public final Set<String> getScannedTrIds() {
        return this.scannedTrIds;
    }

    public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
        return this.stopKeysAndSubstopKeys;
    }

    public int hashCode() {
        return this.scannedTrIds.hashCode() + (this.stopKeysAndSubstopKeys.hashCode() * 31);
    }

    public String toString() {
        return "UnscanPackagesShimContract(stopKeysAndSubstopKeys=" + this.stopKeysAndSubstopKeys + ", scannedTrIds=" + this.scannedTrIds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
