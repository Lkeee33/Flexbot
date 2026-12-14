package io.fotoapparat.characteristic;

import android.hardware.Camera;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import io.fotoapparat.exception.camera.CameraException;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: LensPositionCharacteristic.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class LensPositionCharacteristicKt {
    private static final int CAMERA_FACING_EXTERNAL = 2;

    public static final int toCameraId(LensPosition receiver$0) {
        Integer next;
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Iterator<Integer> it = RangesKt___RangesKt.until(0, Camera.getNumberOfCameras()).iterator();
        do {
            if (!((IntProgressionIterator) it).hasNext) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(receiver$0, CameraInfoProviderKt.getCharacteristics(next.intValue()).lensPosition));
        Integer num = next;
        if (num != null) {
            return num.intValue();
        }
        throw new CameraException("Device has no camera for the desired lens position(s).", null);
    }

    public static final LensPosition toLensPosition(int i2) {
        if (i2 == 0) {
            return LensPosition.Back.INSTANCE;
        }
        if (i2 == 1) {
            return LensPosition.Front.INSTANCE;
        }
        if (i2 == 2) {
            return LensPosition.External.INSTANCE;
        }
        throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Lens position ", " is not supported."));
    }
}
