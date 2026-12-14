package io.fotoapparat.hardware.orientation;

import com.amazon.bivisandroidkeyattestationsource.Constants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrientationResolver.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class OrientationResolverKt {
    public static final Orientation computeDisplayOrientation(Orientation screenOrientation, Orientation cameraOrientation, boolean z2) {
        Intrinsics.checkParameterIsNotNull(screenOrientation, "screenOrientation");
        Intrinsics.checkParameterIsNotNull(cameraOrientation, "cameraOrientation");
        int i2 = screenOrientation.degrees;
        int i3 = cameraOrientation.degrees;
        return OrientationKt.toOrientation(z2 ? (360 - ((i3 + i2) % 360)) % 360 : ((i3 - i2) + 360) % 360);
    }

    public static final Orientation computeImageOrientation(Orientation deviceOrientation, Orientation cameraOrientation, boolean z2) {
        Intrinsics.checkParameterIsNotNull(deviceOrientation, "deviceOrientation");
        Intrinsics.checkParameterIsNotNull(cameraOrientation, "cameraOrientation");
        int i2 = deviceOrientation.degrees;
        int i3 = cameraOrientation.degrees;
        return OrientationKt.toOrientation(360 - (z2 ? ((i3 - i2) + 360) % 360 : (i3 + i2) % 360));
    }

    public static final Orientation computePreviewOrientation(Orientation screenOrientation, Orientation cameraOrientation, boolean z2) {
        Intrinsics.checkParameterIsNotNull(screenOrientation, "screenOrientation");
        Intrinsics.checkParameterIsNotNull(cameraOrientation, "cameraOrientation");
        return OrientationKt.toOrientation(((((z2 ? -1 : 1) * screenOrientation.degrees) + Constants.KM_TAG_DEVICE_UNIQUE_ATTESTATION) - cameraOrientation.degrees) % 360);
    }
}
