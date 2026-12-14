package com.mrousavy.camera.core.extensions;

import androidx.camera.core.CameraState;
import com.amazon.location.engine.source.fusion.DeviceLocationProviderAdapter;
import com.mrousavy.camera.core.CameraError;
import com.mrousavy.camera.core.CameraInUseError;
import com.mrousavy.camera.core.CameraIsRestrictedError;
import com.mrousavy.camera.core.DoNotDisturbBugError;
import com.mrousavy.camera.core.FatalCameraError;
import com.mrousavy.camera.core.InvalidOutputConfigurationError;
import com.mrousavy.camera.core.MaxCamerasInUseError;
import com.mrousavy.camera.core.RecoverableError;
import com.mrousavy.camera.core.UnknownCameraError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateError+toCameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class StateError_toCameraErrorKt {
    public static final CameraError toCameraError(CameraState.StateError stateError) {
        Intrinsics.checkNotNullParameter(stateError, "<this>");
        switch (stateError.getCode()) {
            case 1:
                return new MaxCamerasInUseError("system", "max-cameras-in-use", "The maximum amount of Cameras available for simultaneous use has been reached!", stateError.getCause());
            case 2:
                return new CameraInUseError(DeviceLocationProviderAdapter.PROVIDER_NAME, "camera-already-in-use", "The given Camera Device is already in use!", stateError.getCause());
            case 3:
                return new RecoverableError("session", "recoverable-error", "An unknown error occurred while creating the Camera Session, but the Camera can recover from it.", stateError.getCause());
            case 4:
                return new InvalidOutputConfigurationError("session", "invalid-output-configuration", "Failed to configure the Camera Session because the output/stream configurations are invalid!", stateError.getCause());
            case 5:
                return new CameraIsRestrictedError("system", "camera-is-restricted", "Camera functionality is not available because it has been restricted by the operating system, possibly due to a device policy.", stateError.getCause());
            case 6:
                return new FatalCameraError(DeviceLocationProviderAdapter.PROVIDER_NAME, "fatal-error", "An unknown fatal error occurred in the Camera HAL! Try restarting the phone.", stateError.getCause());
            case 7:
                return new DoNotDisturbBugError("system", "do-not-disturb-bug", "The Camera Device could not be opened because of a bug in Android 9 (API 28) when do-not-disturb mode is enabled! Either update your Android version, or disable do-not-disturb.", stateError.getCause());
            default:
                return new UnknownCameraError(stateError.getCause());
        }
    }
}
