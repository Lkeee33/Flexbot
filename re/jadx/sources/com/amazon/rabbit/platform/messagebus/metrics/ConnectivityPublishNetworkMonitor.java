package com.amazon.rabbit.platform.messagebus.metrics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PublishNetworkMonitor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/platform/messagebus/metrics/ConnectivityPublishNetworkMonitor;", "Lcom/amazon/rabbit/platform/messagebus/metrics/PublishNetworkMonitor;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/net/ConnectivityManager;", "connectivityManager", "()Landroid/net/ConnectivityManager;", "Landroid/net/Network;", "lost", "", "stillAvailableAfterLosing", "(Landroid/net/Network;)Z", "isNetworkAvailable", "()Ljava/lang/Boolean;", "Lkotlin/Function1;", "", "listener", "start", "(Lkotlin/jvm/functions/Function1;)V", "appContext", "Landroid/content/Context;", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@SuppressLint({"MissingPermission"})
public final class ConnectivityPublishNetworkMonitor implements PublishNetworkMonitor {
    private final Context appContext;

    public ConnectivityPublishNetworkMonitor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext != null ? applicationContext : context;
    }

    private final ConnectivityManager connectivityManager() {
        Object systemService = this.appContext.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY);
        if (systemService instanceof ConnectivityManager) {
            return (ConnectivityManager) systemService;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean stillAvailableAfterLosing(Network lost) {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = connectivityManager();
            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
            return (activeNetwork == null || Intrinsics.areEqual(activeNetwork, lost) || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(12)) ? false : true;
        } catch (RuntimeException unused) {
        }
    }

    @Override // com.amazon.rabbit.platform.messagebus.metrics.PublishNetworkMonitor
    public Boolean isNetworkAvailable() {
        try {
            ConnectivityManager connectivityManager = connectivityManager();
            if (connectivityManager != null) {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork == null) {
                    return Boolean.FALSE;
                }
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                boolean z2 = false;
                if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            }
        } catch (RuntimeException unused) {
        }
        return null;
    }

    @Override // com.amazon.rabbit.platform.messagebus.metrics.PublishNetworkMonitor
    public void start(final Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConnectivityManager connectivityManager = connectivityManager();
        if (connectivityManager == null) {
            throw new IllegalStateException("No ConnectivityManager");
        }
        connectivityManager.registerDefaultNetworkCallback(new ConnectivityManager.NetworkCallback() { // from class: com.amazon.rabbit.platform.messagebus.metrics.ConnectivityPublishNetworkMonitor.start.1
            private Boolean last;

            private final void report(boolean available) {
                if (Intrinsics.areEqual(Boolean.valueOf(available), this.last)) {
                    return;
                }
                this.last = Boolean.valueOf(available);
                listener.invoke(Boolean.valueOf(available));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
                Intrinsics.checkNotNullParameter(network, "network");
                Intrinsics.checkNotNullParameter(capabilities, "capabilities");
                report(capabilities.hasCapability(12));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                report(this.stillAvailableAfterLosing(network));
            }
        });
    }
}
