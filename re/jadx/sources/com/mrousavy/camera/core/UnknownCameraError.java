package com.mrousavy.camera.core;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class UnknownCameraError extends CameraError {
    public UnknownCameraError(Throwable th) {
        String message;
        super("unknown", "unknown", (th == null || (message = th.getMessage()) == null) ? "An unknown camera error occured." : message, th);
    }
}
