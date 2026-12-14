package io.fotoapparat.hardware.orientation;

import android.view.OrientationEventListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RotationListener.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RotationListener extends OrientationEventListener {
    public OrientationSensor$onOrientationChanged$1 orientationChanged;

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i2) {
        if (canDetectOrientation()) {
            OrientationSensor$onOrientationChanged$1 orientationSensor$onOrientationChanged$1 = this.orientationChanged;
            if (orientationSensor$onOrientationChanged$1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("orientationChanged");
            }
            orientationSensor$onOrientationChanged$1.invoke(Integer.valueOf(i2));
        }
    }
}
