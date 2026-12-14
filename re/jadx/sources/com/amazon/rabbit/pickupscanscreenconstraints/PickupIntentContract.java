package com.amazon.rabbit.pickupscanscreenconstraints;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.scanconstraints.ScanConstraint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupIntentContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/pickupscanscreenconstraints/PickupIntentContract;", "", "scanConstraint", "Lcom/amazon/rabbit/scanconstraints/ScanConstraint;", "routeId", "", "<init>", "(Lcom/amazon/rabbit/scanconstraints/ScanConstraint;Ljava/lang/String;)V", "getScanConstraint", "()Lcom/amazon/rabbit/scanconstraints/ScanConstraint;", "getRouteId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPickupModels-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupIntentContract {
    private final String routeId;
    private final ScanConstraint scanConstraint;

    public PickupIntentContract(ScanConstraint scanConstraint, String str) {
        Intrinsics.checkNotNullParameter(scanConstraint, "scanConstraint");
        this.scanConstraint = scanConstraint;
        this.routeId = str;
    }

    public static /* synthetic */ PickupIntentContract copy$default(PickupIntentContract pickupIntentContract, ScanConstraint scanConstraint, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scanConstraint = pickupIntentContract.scanConstraint;
        }
        if ((i2 & 2) != 0) {
            str = pickupIntentContract.routeId;
        }
        return pickupIntentContract.copy(scanConstraint, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScanConstraint getScanConstraint() {
        return this.scanConstraint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    public final PickupIntentContract copy(ScanConstraint scanConstraint, String routeId) {
        Intrinsics.checkNotNullParameter(scanConstraint, "scanConstraint");
        return new PickupIntentContract(scanConstraint, routeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupIntentContract)) {
            return false;
        }
        PickupIntentContract pickupIntentContract = (PickupIntentContract) other;
        return this.scanConstraint == pickupIntentContract.scanConstraint && Intrinsics.areEqual(this.routeId, pickupIntentContract.routeId);
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final ScanConstraint getScanConstraint() {
        return this.scanConstraint;
    }

    public int hashCode() {
        int iHashCode = this.scanConstraint.hashCode() * 31;
        String str = this.routeId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PickupIntentContract(scanConstraint=" + this.scanConstraint + ", routeId=" + this.routeId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
