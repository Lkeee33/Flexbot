package com.amazon.majixplatform.connectivity;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectivityMonitor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u000e\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\r\u0010\u0018\u001a\u00020\u0019H\u0001¢\u0006\u0002\b\u001aR\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/majixplatform/connectivity/DefaultNetworkStrategy;", "Lcom/amazon/majixplatform/connectivity/NetworkCallbackStrategy;", "publish", "Lkotlin/Function1;", "Lcom/amazon/majixplatform/connectivity/ConnectivityState;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "name", "", "getName", "()Ljava/lang/String;", "latest", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "com/amazon/majixplatform/connectivity/DefaultNetworkStrategy$callback$1", "Lcom/amazon/majixplatform/connectivity/DefaultNetworkStrategy$callback$1;", "publishUpdate", "connectivityState", "register", "connectivityManager", "Landroid/net/ConnectivityManager;", "handler", "Landroid/os/Handler;", "unregister", "callbackForTest", "Landroid/net/ConnectivityManager$NetworkCallback;", "callbackForTest$MajixAndroidPlatform_ProdRelease", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultNetworkStrategy implements NetworkCallbackStrategy {
    private final DefaultNetworkStrategy$callback$1 callback;
    private ConnectivityState latest;
    private final String name;
    private final Function1<ConnectivityState, Unit> publish;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.amazon.majixplatform.connectivity.DefaultNetworkStrategy$callback$1] */
    public DefaultNetworkStrategy(Function1<? super ConnectivityState, Unit> publish) {
        Intrinsics.checkNotNullParameter(publish, "publish");
        this.publish = publish;
        this.name = "defaultNetworkCallback";
        this.latest = ConnectivityState.INSTANCE.getUNKNOWN();
        this.callback = new ConnectivityManager.NetworkCallback() { // from class: com.amazon.majixplatform.connectivity.DefaultNetworkStrategy$callback$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            @RequiresApi(29)
            public void onBlockedStatusChanged(Network network, boolean blocked) {
                Intrinsics.checkNotNullParameter(network, "network");
                MLog.i$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), Recorder$RecordingRecord$$ExternalSyntheticOutline0.m("ConnectivityMonitor: blocked status changed to ", blocked), null, null, 12, null);
                DefaultNetworkStrategy defaultNetworkStrategy = this.this$0;
                defaultNetworkStrategy.publishUpdate(ConnectivityState.copy$default(defaultNetworkStrategy.latest, null, false, false, blocked, 7, null));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                Intrinsics.checkNotNullParameter(network, "network");
                Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
                this.this$0.publishUpdate(ConnectivityState.copy$default(ConnectivityMonitor.INSTANCE.toConnectivity$MajixAndroidPlatform_ProdRelease(networkCapabilities), null, false, false, this.this$0.latest.isBlocked(), 7, null));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                MLog.i$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "ConnectivityMonitor: default network lost", null, null, 12, null);
                this.this$0.publishUpdate(ConnectivityState.INSTANCE.getNONE());
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                MLog.i$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "ConnectivityMonitor: no network available", null, null, 12, null);
                this.this$0.publishUpdate(ConnectivityState.INSTANCE.getNONE());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishUpdate(ConnectivityState connectivityState) {
        this.latest = connectivityState;
        this.publish.invoke(connectivityState);
    }

    @VisibleForTesting
    public final ConnectivityManager.NetworkCallback callbackForTest$MajixAndroidPlatform_ProdRelease() {
        return this.callback;
    }

    @Override // com.amazon.majixplatform.connectivity.NetworkCallbackStrategy
    public String getName() {
        return this.name;
    }

    @Override // com.amazon.majixplatform.connectivity.NetworkCallbackStrategy
    public void register(ConnectivityManager connectivityManager, Handler handler) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(handler, "handler");
        connectivityManager.registerDefaultNetworkCallback(this.callback, handler);
    }

    @Override // com.amazon.majixplatform.connectivity.NetworkCallbackStrategy
    public void unregister(ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        connectivityManager.unregisterNetworkCallback(this.callback);
    }
}
