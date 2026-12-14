package org.conscrypt;

import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
final class ArrayUtils {
    private ArrayUtils() {
    }

    public static void checkOffsetAndCount(int i2, int i3, int i4) {
        if ((i3 | i4) < 0 || i3 > i2 || i2 - i3 < i4) {
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("length=", i2, "; regionStart=", i3, "; regionLength=");
            sbM.append(i4);
            throw new ArrayIndexOutOfBoundsException(sbM.toString());
        }
    }
}
