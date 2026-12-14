package com.mrousavy.camera.core;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class InvalidFpsError extends CameraError {
    public InvalidFpsError(int i2) {
        super("format", "invalid-fps", Transition$$ExternalSyntheticLambda2.m(i2, "The given format cannot run at ", " FPS! Make sure your FPS is lower than `format.maxFps` but higher than `format.minFps`."), null);
    }
}
