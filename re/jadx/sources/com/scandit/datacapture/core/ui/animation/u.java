package com.scandit.datacapture.core.ui.animation;

import android.util.FloatProperty;

/* JADX INFO: loaded from: classes19.dex */
public final class u extends FloatPropertyCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FloatProperty f7454a;

    public u(FloatProperty floatProperty) {
        this.f7454a = floatProperty;
    }

    @Override // com.scandit.datacapture.core.ui.animation.FloatPropertyCompat
    public final float getValue(Object obj) {
        return ((Float) this.f7454a.get(obj)).floatValue();
    }

    @Override // com.scandit.datacapture.core.ui.animation.FloatPropertyCompat
    public final void setValue(Object obj, float f2) {
        this.f7454a.setValue(obj, f2);
    }
}
