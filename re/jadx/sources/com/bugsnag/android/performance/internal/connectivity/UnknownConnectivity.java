package com.bugsnag.android.performance.internal.connectivity;

import kotlin.Metadata;

/* JADX INFO: compiled from: Connectivity.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/performance/internal/connectivity/UnknownConnectivity;", "Lcom/bugsnag/android/performance/internal/connectivity/Connectivity;", "<init>", "()V", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UnknownConnectivity implements Connectivity {
    public static final UnknownConnectivity INSTANCE = new UnknownConnectivity();

    private UnknownConnectivity() {
    }

    @Override // com.bugsnag.android.performance.internal.connectivity.Connectivity
    public final ConnectivityStatus getConnectivityStatus() {
        return ConnectivityKt.unknownNetwork;
    }

    @Override // com.bugsnag.android.performance.internal.connectivity.Connectivity
    public final void registerForNetworkChanges() {
    }
}
