package com.bugsnag.android.performance.internal.connectivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.telephony.TelephonyManager;
import androidx.annotation.RequiresApi;
import com.bugsnag.android.performance.internal.BugsnagPerformanceImpl$startUnderLock$bsgWorker$1$connectivity$1;
import com.bugsnag.android.performance.internal.ContextExtensionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Connectivity.kt */
/* JADX INFO: loaded from: classes27.dex */
@RequiresApi(24)
public class ConnectivityApi24 extends ConnectivityManager.NetworkCallback implements Connectivity {
    public final Function1<ConnectivityStatus, Unit> callback;
    public final ConnectivityManager cm;
    public ConnectivityStatus connectivityStatus;
    public final TelephonyManager tm;

    public ConnectivityApi24(Context context, ConnectivityManager cm, BugsnagPerformanceImpl$startUnderLock$bsgWorker$1$connectivity$1 bugsnagPerformanceImpl$startUnderLock$bsgWorker$1$connectivity$1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cm, "cm");
        this.cm = cm;
        this.callback = bugsnagPerformanceImpl$startUnderLock$bsgWorker$1$connectivity$1;
        this.tm = ContextExtensionsKt.getTelephonyManagerFrom(context);
        this.connectivityStatus = networkCapabilitiesToStatus(ContextExtensionsKt.safeGetNetworkCapabilities(cm, cm.getActiveNetwork()));
    }

    public static String nameForDataNetworkType(int i2) {
        switch (i2) {
            case 1:
                return "gprs";
            case 2:
                return "edge";
            case 3:
                return "umts";
            case 4:
                return "cdma";
            case 5:
                return "evdo_0";
            case 6:
                return "evdo_a";
            case 7:
                return "cdma2000_1xrtt";
            case 8:
                return "hsdpa";
            case 9:
                return "hsupa";
            case 10:
                return "hspa";
            case 11:
                return "iden";
            case 12:
                return "evdo_b";
            case 13:
                return "lte";
            case 14:
                return "ehrpd";
            case 15:
                return "hspap";
            case 16:
                return "gsm";
            case 17:
                return "td_scdma";
            case 18:
                return "iwlan";
            case 19:
            default:
                return "unknown";
            case 20:
                return "nr";
        }
    }

    public static NetworkType networkTypeFor(NetworkCapabilities capabilities) {
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        if (capabilities.hasTransport(3) || capabilities.hasTransport(8)) {
            return NetworkType.WIRED;
        }
        if (capabilities.hasTransport(1)) {
            return NetworkType.WIFI;
        }
        return capabilities.hasTransport(0) ? NetworkType.CELL : NetworkType.UNKNOWN;
    }

    @Override // com.bugsnag.android.performance.internal.connectivity.Connectivity
    public final ConnectivityStatus getConnectivityStatus() {
        return this.connectivityStatus;
    }

    public ConnectionMetering meteringFor(NetworkCapabilities capabilities) {
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        if (capabilities.hasTransport(1)) {
            return ConnectionMetering.UNMETERED;
        }
        if (capabilities.hasTransport(3) || capabilities.hasTransport(8)) {
            return ConnectionMetering.UNMETERED;
        }
        return capabilities.hasTransport(0) ? ConnectionMetering.POTENTIALLY_METERED : ConnectionMetering.DISCONNECTED;
    }

    public final ConnectivityStatus networkCapabilitiesToStatus(NetworkCapabilities capabilities) {
        TelephonyManager telephonyManager;
        if (capabilities == null) {
            return ConnectivityKt.unknownNetwork;
        }
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        boolean z2 = capabilities.hasCapability(12) && capabilities.hasCapability(16);
        ConnectionMetering connectionMeteringMeteringFor = meteringFor(capabilities);
        NetworkType networkTypeNetworkTypeFor = networkTypeFor(capabilities);
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        String strNameForDataNetworkType = null;
        if (networkTypeFor(capabilities) == NetworkType.CELL && (telephonyManager = this.tm) != null) {
            try {
                strNameForDataNetworkType = nameForDataNetworkType(telephonyManager.getDataNetworkType());
            } catch (Exception unused) {
            }
        }
        return new ConnectivityStatus(z2, connectionMeteringMeteringFor, networkTypeNetworkTypeFor, strNameForDataNetworkType);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        updateActiveNetwork();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z2) {
        Intrinsics.checkNotNullParameter(network, "network");
        updateActiveNetwork();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        updateActiveNetwork();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(linkProperties, "linkProperties");
        updateActiveNetwork();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        updateActiveNetwork();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        updateActiveNetwork();
    }

    @Override // com.bugsnag.android.performance.internal.connectivity.Connectivity
    public final void registerForNetworkChanges() {
        try {
            Result.Companion companion = Result.Companion;
            this.cm.registerDefaultNetworkCallback(this);
            Result.m21538constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void updateActiveNetwork() {
        ConnectivityManager connectivityManager = this.cm;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        Function1<ConnectivityStatus, Unit> function1 = this.callback;
        if (activeNetwork == null) {
            ConnectivityStatus newStatus = ConnectivityKt.noNetwork;
            Intrinsics.checkNotNullParameter(newStatus, "newStatus");
            if (Intrinsics.areEqual(this.connectivityStatus, newStatus)) {
                return;
            }
            this.connectivityStatus = newStatus;
            if (function1 != null) {
                function1.invoke(newStatus);
                return;
            }
            return;
        }
        NetworkCapabilities networkCapabilitiesSafeGetNetworkCapabilities = ContextExtensionsKt.safeGetNetworkCapabilities(connectivityManager, activeNetwork);
        if (networkCapabilitiesSafeGetNetworkCapabilities == null) {
            return;
        }
        ConnectivityStatus newStatus2 = networkCapabilitiesToStatus(networkCapabilitiesSafeGetNetworkCapabilities);
        Intrinsics.checkNotNullParameter(newStatus2, "newStatus");
        if (Intrinsics.areEqual(this.connectivityStatus, newStatus2)) {
            return;
        }
        this.connectivityStatus = newStatus2;
        if (function1 != null) {
            function1.invoke(newStatus2);
        }
    }
}
