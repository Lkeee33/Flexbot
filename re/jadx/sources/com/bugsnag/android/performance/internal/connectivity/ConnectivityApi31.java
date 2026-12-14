package com.bugsnag.android.performance.internal.connectivity;

import android.net.NetworkCapabilities;
import androidx.annotation.RequiresApi;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Connectivity.kt */
/* JADX INFO: loaded from: classes27.dex */
@RequiresApi(31)
public final class ConnectivityApi31 extends ConnectivityApi24 {
    @Override // com.bugsnag.android.performance.internal.connectivity.ConnectivityApi24
    public final ConnectionMetering meteringFor(NetworkCapabilities capabilities) {
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        return (capabilities.hasCapability(11) || capabilities.hasCapability(25)) ? ConnectionMetering.UNMETERED : super.meteringFor(capabilities);
    }
}
