package com.scandit.datacapture.core.internal.module.device.profiles.camera;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.areEqual("continuous-picture", "continuous-picture") && Intrinsics.areEqual("continuous-video", "continuous-video") && Intrinsics.areEqual("auto", "auto");
    }

    public final int hashCode() {
        return 901231954;
    }

    public final String toString() {
        return "CameraParametersKeys(focusModeContinuousPicture=continuous-picture, focusModeContinuousVideo=continuous-video, focusModeAuto=auto)";
    }
}
