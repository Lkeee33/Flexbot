package com.amazon.majixplatform.connectivity;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkStatusProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/majixplatform/connectivity/NetworkMetricSnapshot;", "", "isConnected", "", "networkType", "", "cellularSignal", "Lcom/amazon/majixplatform/connectivity/CellularSignalState;", "<init>", "(ZLjava/lang/String;Lcom/amazon/majixplatform/connectivity/CellularSignalState;)V", "()Z", "getNetworkType", "()Ljava/lang/String;", "getCellularSignal", "()Lcom/amazon/majixplatform/connectivity/CellularSignalState;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NetworkMetricSnapshot {
    private final CellularSignalState cellularSignal;
    private final boolean isConnected;
    private final String networkType;

    public NetworkMetricSnapshot(boolean z2, String networkType, CellularSignalState cellularSignal) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        Intrinsics.checkNotNullParameter(cellularSignal, "cellularSignal");
        this.isConnected = z2;
        this.networkType = networkType;
        this.cellularSignal = cellularSignal;
    }

    public static /* synthetic */ NetworkMetricSnapshot copy$default(NetworkMetricSnapshot networkMetricSnapshot, boolean z2, String str, CellularSignalState cellularSignalState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = networkMetricSnapshot.isConnected;
        }
        if ((i2 & 2) != 0) {
            str = networkMetricSnapshot.networkType;
        }
        if ((i2 & 4) != 0) {
            cellularSignalState = networkMetricSnapshot.cellularSignal;
        }
        return networkMetricSnapshot.copy(z2, str, cellularSignalState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsConnected() {
        return this.isConnected;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNetworkType() {
        return this.networkType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CellularSignalState getCellularSignal() {
        return this.cellularSignal;
    }

    public final NetworkMetricSnapshot copy(boolean isConnected, String networkType, CellularSignalState cellularSignal) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        Intrinsics.checkNotNullParameter(cellularSignal, "cellularSignal");
        return new NetworkMetricSnapshot(isConnected, networkType, cellularSignal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkMetricSnapshot)) {
            return false;
        }
        NetworkMetricSnapshot networkMetricSnapshot = (NetworkMetricSnapshot) other;
        return this.isConnected == networkMetricSnapshot.isConnected && Intrinsics.areEqual(this.networkType, networkMetricSnapshot.networkType) && Intrinsics.areEqual(this.cellularSignal, networkMetricSnapshot.cellularSignal);
    }

    public final CellularSignalState getCellularSignal() {
        return this.cellularSignal;
    }

    public final String getNetworkType() {
        return this.networkType;
    }

    public int hashCode() {
        return this.cellularSignal.hashCode() + c$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isConnected) * 31, 31, this.networkType);
    }

    public final boolean isConnected() {
        return this.isConnected;
    }

    public String toString() {
        boolean z2 = this.isConnected;
        String str = this.networkType;
        CellularSignalState cellularSignalState = this.cellularSignal;
        StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("NetworkMetricSnapshot(isConnected=", ", networkType=", str, ", cellularSignal=", z2);
        sbM.append(cellularSignalState);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
