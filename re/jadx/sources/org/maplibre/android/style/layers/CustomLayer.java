package org.maplibre.android.style.layers;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes21.dex */
public class CustomLayer extends Layer {
    @Keep
    public CustomLayer(long j2) {
        super(j2);
    }

    @Override // org.maplibre.android.style.layers.Layer
    @Keep
    public native void finalize() throws Throwable;

    @Keep
    public native void initialize(String str, long j2);

    @Keep
    @Deprecated
    public void update() {
    }
}
