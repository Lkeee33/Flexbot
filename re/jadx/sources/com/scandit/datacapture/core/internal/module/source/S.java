package com.scandit.datacapture.core.internal.module.source;

import android.util.Range;
import com.scandit.datacapture.core.internal.module.device.profiles.camera.CameraProfile;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class S {
    public static final Range a(CameraProfile cameraProfile, float f2, Range[] frameRateRanges, boolean z2, NativeCameraApi cameraApi, NativePreferredFrameRateRange nativePreferredFrameRateRange) {
        Integer num;
        Intrinsics.checkNotNullParameter(cameraProfile, "cameraProfile");
        Intrinsics.checkNotNullParameter(frameRateRanges, "frameRateRanges");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(cameraApi, "<this>");
        int i2 = P.f6441a[cameraApi.ordinal()];
        int i3 = 1;
        if (i2 == 1) {
            i3 = 1000;
        } else if (i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNullParameter(cameraProfile, "cameraProfile");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(frameRateRanges, "frameRateRanges");
        Q frameRateRangeSelector = new Q(cameraApi, cameraProfile, frameRateRanges, nativePreferredFrameRateRange);
        if (!z2) {
            return frameRateRangeSelector.a(f2);
        }
        float f3 = i3 * 20.0f;
        Intrinsics.checkNotNullParameter(frameRateRangeSelector, "frameRateRangeSelector");
        Range rangeA = frameRateRangeSelector.a(25.0f);
        if (f3 >= ((rangeA == null || (num = (Integer) rangeA.getUpper()) == null) ? 0 : num.intValue())) {
            rangeA = null;
        }
        return rangeA == null ? frameRateRangeSelector.a(f2) : rangeA;
    }
}
