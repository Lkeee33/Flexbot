package io.fotoapparat.hardware.orientation;

/* JADX INFO: compiled from: Rotation.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RotationKt {
    public static final int toClosestRightAngle(int i2) {
        return (((i2 / 90) + (i2 % 90 > 45 ? 1 : 0)) * 90) % 360;
    }
}
