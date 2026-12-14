package com.bugsnag.android.performance.internal.connectivity;

import androidx.annotation.RestrictTo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Connectivity.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class ConnectivityKt {
    private static final ConnectivityStatus noNetwork;
    private static final ConnectivityStatus unknownNetwork;

    static {
        ConnectionMetering connectionMetering = ConnectionMetering.DISCONNECTED;
        unknownNetwork = new ConnectivityStatus(false, connectionMetering, NetworkType.UNKNOWN, null);
        noNetwork = new ConnectivityStatus(false, connectionMetering, NetworkType.UNAVAILABLE, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final boolean shouldAttemptDelivery(Connectivity connectivity) {
        Intrinsics.checkNotNullParameter(connectivity, "<this>");
        return connectivity.getConnectivityStatus().networkType == NetworkType.UNKNOWN || connectivity.getConnectivityStatus().hasConnection;
    }
}
