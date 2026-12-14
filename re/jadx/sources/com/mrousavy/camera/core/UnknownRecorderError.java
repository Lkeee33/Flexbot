package com.mrousavy.camera.core;

import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class UnknownRecorderError extends RecorderError {
    public UnknownRecorderError(boolean z2, Throwable th) {
        super("recorder-error", Camera2CameraImpl$$ExternalSyntheticOutline1.m("An error occurred while recording a video! ", CameraErrorKt.getVideoCapturedMessage(z2), " ", th != null ? th.getMessage() : null), th, z2);
    }
}
