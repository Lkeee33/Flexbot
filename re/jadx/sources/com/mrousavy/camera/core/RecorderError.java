package com.mrousavy.camera.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public class RecorderError extends CameraError {
    public final boolean wasVideoRecorded;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecorderError(String id, String message, Throwable th, boolean z2) {
        super("capture", id, message, th);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(message, "message");
        this.wasVideoRecorded = z2;
    }
}
