package androidx.camera.core.impl.utils;

import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.camera.core.Logger;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: loaded from: classes.dex */
public final class CameraOrientationUtil {
    private static final String TAG = "CameraOrientationUtil";

    private CameraOrientationUtil() {
    }

    public static int degreesToSurfaceRotation(int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 == 90) {
            return 1;
        }
        if (i2 == 180) {
            return 2;
        }
        if (i2 == 270) {
            return 3;
        }
        throw new IllegalStateException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid sensor rotation: "));
    }

    public static int getRelativeImageRotation(int i2, int i3, boolean z2) {
        int i4 = z2 ? ((i3 - i2) + 360) % 360 : (i3 + i2) % 360;
        if (Logger.isVerboseEnabled(TAG)) {
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("getRelativeImageRotation: destRotationDegrees=", i2, ", sourceRotationDegrees=", i3, ", isOppositeFacing=");
            sbM.append(z2);
            sbM.append(", result=");
            sbM.append(i4);
            Logger.d(TAG, sbM.toString());
        }
        return i4;
    }

    public static int surfaceRotationToDegrees(int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 == 1) {
            return 90;
        }
        if (i2 == 2) {
            return 180;
        }
        if (i2 == 3) {
            return 270;
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Unsupported surface rotation: "));
    }
}
