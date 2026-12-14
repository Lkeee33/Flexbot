package com.bugsnag.android.performance.internal.connectivity;

import androidx.annotation.RestrictTo;
import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Connectivity.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ConnectivityStatus {
    public final boolean hasConnection;
    public final ConnectionMetering metering;
    public final String networkSubType;
    public final NetworkType networkType;

    public ConnectivityStatus(boolean z2, ConnectionMetering metering, NetworkType networkType, String str) {
        Intrinsics.checkNotNullParameter(metering, "metering");
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        this.hasConnection = z2;
        this.metering = metering;
        this.networkType = networkType;
        this.networkSubType = str;
    }

    public static ConnectivityStatus copy$default(ConnectivityStatus connectivityStatus, boolean z2, ConnectionMetering metering, NetworkType networkType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = connectivityStatus.hasConnection;
        }
        if ((i2 & 2) != 0) {
            metering = connectivityStatus.metering;
        }
        if ((i2 & 4) != 0) {
            networkType = connectivityStatus.networkType;
        }
        if ((i2 & 8) != 0) {
            str = connectivityStatus.networkSubType;
        }
        connectivityStatus.getClass();
        Intrinsics.checkNotNullParameter(metering, "metering");
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        return new ConnectivityStatus(z2, metering, networkType, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConnectivityStatus)) {
            return false;
        }
        ConnectivityStatus connectivityStatus = (ConnectivityStatus) obj;
        return this.hasConnection == connectivityStatus.hasConnection && this.metering == connectivityStatus.metering && this.networkType == connectivityStatus.networkType && Intrinsics.areEqual(this.networkSubType, connectivityStatus.networkSubType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int hashCode() {
        boolean z2 = this.hasConnection;
        ?? r0 = z2;
        if (z2) {
            r0 = 1;
        }
        int iHashCode = (this.networkType.hashCode() + ((this.metering.hashCode() + (r0 * 31)) * 31)) * 31;
        String str = this.networkSubType;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectivityStatus(hasConnection=");
        sb.append(this.hasConnection);
        sb.append(", metering=");
        sb.append(this.metering);
        sb.append(", networkType=");
        sb.append(this.networkType);
        sb.append(", networkSubType=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.networkSubType, sb);
    }
}
