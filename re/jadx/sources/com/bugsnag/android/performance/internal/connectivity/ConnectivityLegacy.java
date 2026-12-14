package com.bugsnag.android.performance.internal.connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bugsnag.android.performance.internal.ContextExtensionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Connectivity.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/bugsnag/android/performance/internal/connectivity/ConnectivityLegacy;", "Landroid/content/BroadcastReceiver;", "Lcom/bugsnag/android/performance/internal/connectivity/Connectivity;", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ConnectivityLegacy extends BroadcastReceiver implements Connectivity {
    public ConnectivityLegacy() {
        throw null;
    }

    @Override // com.bugsnag.android.performance.internal.connectivity.Connectivity
    public final ConnectivityStatus getConnectivityStatus() {
        return null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        throw null;
    }

    @Override // com.bugsnag.android.performance.internal.connectivity.Connectivity
    public final void registerForNetworkChanges() {
        try {
            Result.Companion companion = Result.Companion;
            Result.m21538constructorimpl(ContextExtensionsKt.registerReceiverSafe(null, this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE")));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
    }
}
