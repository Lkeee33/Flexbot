package io.fotoapparat.characteristic;

import android.hardware.Camera;
import io.fotoapparat.hardware.orientation.OrientationKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraInfoProvider.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CameraInfoProviderKt {
    public static final Characteristics getCharacteristics(int i2) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i2, cameraInfo);
        LensPosition lensPosition = LensPositionCharacteristicKt.toLensPosition(cameraInfo.facing);
        return new Characteristics(i2, lensPosition, OrientationKt.toOrientation(cameraInfo.orientation), Intrinsics.areEqual(lensPosition, LensPosition.Front.INSTANCE));
    }
}
