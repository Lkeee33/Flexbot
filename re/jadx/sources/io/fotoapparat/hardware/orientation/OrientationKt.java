package io.fotoapparat.hardware.orientation;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: Orientation.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class OrientationKt {
    public static final Orientation toOrientation(int i2) {
        if (i2 != 0) {
            if (i2 == 90) {
                return Orientation.Horizontal.Landscape.INSTANCE;
            }
            if (i2 == 180) {
                return Orientation.Vertical.ReversePortrait.INSTANCE;
            }
            if (i2 == 270) {
                return Orientation.Horizontal.ReverseLandscape.INSTANCE;
            }
            if (i2 != 360) {
                throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Cannot convert ", " to absolute Orientation."));
            }
        }
        return Orientation.Vertical.Portrait.INSTANCE;
    }
}
