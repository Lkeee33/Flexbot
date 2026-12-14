package org.maplibre.android.maps.renderer;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes21.dex */
@Keep
class MapRendererRunnable implements Runnable {
    private final long nativePtr;

    public MapRendererRunnable(long j2) {
        this.nativePtr = j2;
    }

    private native void nativeInitialize();

    public native void finalize() throws Throwable;

    @Override // java.lang.Runnable
    public native void run();
}
