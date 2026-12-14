package org.maplibre.android.gestures;

/* JADX INFO: loaded from: classes21.dex */
public final class MultiFingerDistancesObject {
    public final float currFingersDiffX;
    public final float currFingersDiffXY;
    public final float currFingersDiffY;
    public final float prevFingersDiffX;
    public final float prevFingersDiffY;

    public MultiFingerDistancesObject(float f2, float f3, float f4, float f5) {
        this.prevFingersDiffX = f2;
        this.prevFingersDiffY = f3;
        this.currFingersDiffX = f4;
        this.currFingersDiffY = f5;
        Math.sqrt((f3 * f3) + (f2 * f2));
        this.currFingersDiffXY = (float) Math.sqrt((f5 * f5) + (f4 * f4));
    }
}
