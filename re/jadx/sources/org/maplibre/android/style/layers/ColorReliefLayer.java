package org.maplibre.android.style.layers;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes21.dex */
@UiThread
public class ColorReliefLayer extends Layer {
    @Keep
    public ColorReliefLayer(long j2) {
        super(j2);
    }

    @NonNull
    @Keep
    private native Object nativeGetColorReliefColor();

    @NonNull
    @Keep
    private native Object nativeGetColorReliefOpacity();

    @NonNull
    @Keep
    private native TransitionOptions nativeGetColorReliefOpacityTransition();

    @Keep
    private native void nativeSetColorReliefOpacityTransition(long j2, long j3);

    @Override // org.maplibre.android.style.layers.Layer
    @Keep
    public native void finalize() throws Throwable;

    @Keep
    public native void initialize(String str, String str2);
}
