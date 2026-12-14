package com.airbnb.lottie.value;

/* JADX INFO: loaded from: classes22.dex */
public class ScaleXY {
    public float scaleX;
    public float scaleY;

    public ScaleXY() {
        this(1.0f, 1.0f);
    }

    public ScaleXY(float f2, float f3) {
        this.scaleX = f2;
        this.scaleY = f3;
    }

    public final String toString() {
        return this.scaleX + "x" + this.scaleY;
    }
}
