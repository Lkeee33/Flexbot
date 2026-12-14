package com.scandit.datacapture.barcode.internal.sdk.count.ui.mapeditor.components;

/* JADX INFO: loaded from: classes19.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5680b;

    public a(float f2, float f3) {
        this.f5679a = f2;
        this.f5680b = f3;
    }

    public final float a(float f2) {
        return (f2 * this.f5680b) + ((1.0f - f2) * this.f5679a);
    }
}
