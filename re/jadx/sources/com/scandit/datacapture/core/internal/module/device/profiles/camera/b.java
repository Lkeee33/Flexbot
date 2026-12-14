package com.scandit.datacapture.core.internal.module.device.profiles.camera;

import com.scandit.datacapture.core.internal.module.source.NativeCameraApi;
import com.scandit.datacapture.core.internal.module.source.NativeFocusStrategy;

/* JADX INFO: loaded from: classes19.dex */
public abstract class b {
    public static NativeFocusStrategy a() {
        return NativeFocusStrategy.CONTINUOUS_UNTIL_NO_SCAN;
    }

    public static NativeCameraApi b() {
        return NativeCameraApi.CAMERA2;
    }

    public static boolean c() {
        return true;
    }
}
