package io.fotoapparat.hardware.orientation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrientationState.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class OrientationState {
    public final Orientation deviceOrientation;
    public final Orientation screenOrientation;

    public OrientationState(Orientation deviceOrientation, Orientation screenOrientation) {
        Intrinsics.checkParameterIsNotNull(deviceOrientation, "deviceOrientation");
        Intrinsics.checkParameterIsNotNull(screenOrientation, "screenOrientation");
        this.deviceOrientation = deviceOrientation;
        this.screenOrientation = screenOrientation;
    }

    public static OrientationState copy$default(OrientationState orientationState, Orientation deviceOrientation, Orientation screenOrientation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            deviceOrientation = orientationState.deviceOrientation;
        }
        if ((i2 & 2) != 0) {
            screenOrientation = orientationState.screenOrientation;
        }
        orientationState.getClass();
        Intrinsics.checkParameterIsNotNull(deviceOrientation, "deviceOrientation");
        Intrinsics.checkParameterIsNotNull(screenOrientation, "screenOrientation");
        return new OrientationState(deviceOrientation, screenOrientation);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrientationState)) {
            return false;
        }
        OrientationState orientationState = (OrientationState) obj;
        return Intrinsics.areEqual(this.deviceOrientation, orientationState.deviceOrientation) && Intrinsics.areEqual(this.screenOrientation, orientationState.screenOrientation);
    }

    public final int hashCode() {
        Orientation orientation = this.deviceOrientation;
        int iHashCode = (orientation != null ? orientation.hashCode() : 0) * 31;
        Orientation orientation2 = this.screenOrientation;
        return iHashCode + (orientation2 != null ? orientation2.hashCode() : 0);
    }

    public final String toString() {
        return "OrientationState(deviceOrientation=" + this.deviceOrientation + ", screenOrientation=" + this.screenOrientation + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
