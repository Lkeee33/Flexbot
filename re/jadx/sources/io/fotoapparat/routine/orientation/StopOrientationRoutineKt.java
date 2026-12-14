package io.fotoapparat.routine.orientation;

import io.fotoapparat.hardware.orientation.OrientationSensor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopOrientationRoutine.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class StopOrientationRoutineKt {
    public static final void stopMonitoring(OrientationSensor receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        receiver$0.rotationListener.disable();
    }
}
