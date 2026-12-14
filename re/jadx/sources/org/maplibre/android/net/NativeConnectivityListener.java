package org.maplibre.android.net;

import androidx.annotation.Keep;
import org.maplibre.android.LibraryLoader;

/* JADX INFO: loaded from: classes21.dex */
class NativeConnectivityListener implements ConnectivityListener {

    @Keep
    private boolean invalidated;

    @Keep
    private long nativePtr;

    static {
        LibraryLoader.load();
    }

    public NativeConnectivityListener() {
        initialize();
    }

    @Keep
    public NativeConnectivityListener(long j2) {
        this.nativePtr = j2;
    }

    @Keep
    public native void finalize() throws Throwable;

    @Keep
    public native void initialize();

    @Keep
    public native void nativeOnConnectivityStateChanged(boolean z2);

    @Override // org.maplibre.android.net.ConnectivityListener
    public final void onNetworkStateChanged(boolean z2) {
        nativeOnConnectivityStateChanged(z2);
    }
}
